package com.apple.android.music.playback.player.mediasource;

import android.net.Uri;
import android.util.SparseArray;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Stack;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SinfExtractor {
    private static final int OFFSET_DRMI = 86;
    private static final int OFFSET_DRMS = 36;
    private static final int OFFSET_DRMT = 46;
    private static final int OFFSET_P608 = 16;
    private static final int STATE_COMPLETE = 3;
    private static final int STATE_READ_ATOM = 2;
    private static final int STATE_READ_HEADER = 1;
    private static final String TAG = "SinfExtractor";
    private final File assetFile;
    private ParsableByteArray atomData;
    private ParsableByteArray atomHeader;
    private long atomSize;
    private int atomType;
    private Stack<Atom.ContainerAtom> containers;
    private int currentState;
    private int headerBytesRead = 0;
    private byte[] sinf1;
    private byte[] sinf2;
    private SparseArray<byte[]> sinfs1;
    private SparseArray<byte[]> sinfs2;
    private static final int ATOM_TYPE_UUID = Util.getIntegerCodeForString("UUID");
    private static final int SCHEME_TYPE_ITUNES = Util.getIntegerCodeForString(C16311C.CENC_TYPE_itun);

    public SinfExtractor(File file) {
        this.assetFile = file;
    }

    private static boolean canHandleStream(Extractor extractor, ExtractorInput extractorInput) throws InterruptedException, IOException {
        try {
            return extractor.sniff(extractorInput);
        } catch (IOException unused) {
            throw new IOException("IOException canHandleStream");
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException("InterruptedException canHandleStream");
        }
    }

    private static boolean hasExtractor(ExtractorInput extractorInput) throws InterruptedException, IOException {
        for (Extractor extractor : new DefaultExtractorsFactory().setMp3ExtractorFlags(1).mo32310createExtractors()) {
            extractorInput.resetPeekPosition();
            if (canHandleStream(extractor, extractorInput)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDrmAtom(int i10) {
        return i10 == 1685220723 || i10 == 1685220713 || i10 == 1685220724 || i10 == 1882599480;
    }

    private static boolean isMp4(ExtractorInput extractorInput) throws InterruptedException, IOException {
        try {
            return new Mp4Extractor().sniff(extractorInput);
        } catch (IOException unused) {
            throw new IOException("IOException isMp4");
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException("InterruptedException isMp4");
        }
    }

    private static boolean isValidSinf(ParsableByteArray parsableByteArray, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            parsableByteArray.setPosition(i12);
            int i13 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1935894637) {
                parsableByteArray.skipBytes(4);
                return parsableByteArray.readInt() == SCHEME_TYPE_ITUNES;
            }
            i12 += i13;
        }
        return false;
    }

    private void onAtomRead(long j10) {
        while (!this.containers.isEmpty() && this.containers.peek().endPosition == j10) {
            Atom.ContainerAtom containerAtomPop = this.containers.pop();
            if (containerAtomPop.type == 1836019574) {
                this.currentState = 3;
                this.containers.clear();
            } else if (!this.containers.isEmpty()) {
                this.containers.peek().add(containerAtomPop);
            }
            int i10 = containerAtomPop.type;
            if (i10 == 1937007212) {
                parseStsdAtom(containerAtomPop.getLeafAtomOfType(Atom.TYPE_stsd));
            } else if (i10 == 1953653099) {
                int tkHdAtom = parseTkHdAtom(containerAtomPop.getLeafAtomOfType(Atom.TYPE_tkhd));
                byte[] bArr = this.sinf1;
                if (bArr.length > 0) {
                    this.sinfs1.put(tkHdAtom, bArr);
                    this.sinfs2.put(tkHdAtom, this.sinf2);
                }
                this.sinf1 = new byte[0];
                this.sinf2 = new byte[0];
            }
        }
        if (this.currentState != 3) {
            this.currentState = 1;
            this.headerBytesRead = 0;
        }
    }

    private static boolean parseContainerAtom(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212;
    }

    private void parseDrmAtom(ParsableByteArray parsableByteArray, int i10, int i11, int i12) {
        int i13 = i12 + i10;
        while (i13 - i10 < i11) {
            parsableByteArray.setPosition(i13);
            int i14 = parsableByteArray.readInt();
            int i15 = parsableByteArray.readInt();
            toReadableAtomName(i15);
            if (i15 == 1936289382 && isValidSinf(parsableByteArray, i13, i14)) {
                this.sinf1 = new byte[i14];
                parsableByteArray.setPosition(i13);
                byte[] bArr = this.sinf1;
                parsableByteArray.readBytes(bArr, 0, bArr.length);
            } else if (i15 == ATOM_TYPE_UUID) {
                this.sinf2 = new byte[i14];
                parsableByteArray.setPosition(i13);
                byte[] bArr2 = this.sinf2;
                parsableByteArray.readBytes(bArr2, 0, bArr2.length);
            }
            i13 += i14;
        }
    }

    private static boolean parseLeafAtom(int i10) {
        return i10 == 1953196132 || i10 == 1937011556;
    }

    private void parseStsdAtom(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(12);
        int i10 = parsableByteArray.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            int position = parsableByteArray.getPosition();
            int i12 = parsableByteArray.readInt();
            int i13 = parsableByteArray.readInt();
            toReadableAtomName(i13);
            if (isDrmAtom(i13)) {
                if (i13 == 1685220723) {
                    parseDrmAtom(parsableByteArray, position, i12, 36);
                } else if (i13 == 1685220713) {
                    parseDrmAtom(parsableByteArray, position, i12, 86);
                } else if (i13 == 1685220724) {
                    parseDrmAtom(parsableByteArray, position, i12, 46);
                } else if (i13 == 1882599480) {
                    parseDrmAtom(parsableByteArray, position, i12, 16);
                }
            }
        }
    }

    private int parseTkHdAtom(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readInt();
    }

    private void readAtom(ExtractorInput extractorInput) throws InterruptedException, IOException {
        try {
            long j10 = this.atomSize - ((long) this.headerBytesRead);
            long position = extractorInput.getPosition() + j10;
            ParsableByteArray parsableByteArray = this.atomData;
            if (parsableByteArray != null) {
                extractorInput.readFully(parsableByteArray.data, this.headerBytesRead, (int) j10);
                if (!this.containers.isEmpty()) {
                    this.containers.peek().add(new Atom.LeafAtom(this.atomType, this.atomData));
                }
            } else {
                extractorInput.skipFully((int) j10);
            }
            onAtomRead(position);
        } catch (IOException e10) {
            String message = e10.getMessage();
            if (message == null || message.isEmpty()) {
                message = "IOException readAtom atomType: " + toReadableAtomName(this.atomType) + " size: " + this.atomSize + " headerBytesRead: " + this.headerBytesRead;
            }
            throw new IOException(message);
        } catch (InterruptedException e11) {
            String message2 = e11.getMessage();
            if (message2 == null || message2.isEmpty()) {
                message2 = "InterruptedException readAtom atomType: " + toReadableAtomName(this.atomType) + " size: " + this.atomSize + " headerBytesRead: " + this.headerBytesRead;
            }
            throw new InterruptedException(message2);
        }
    }

    private void readAtomHeader(ExtractorInput extractorInput) throws InterruptedException, IOException {
        try {
            extractorInput.read(this.atomHeader.data, 0, 8);
            if (this.headerBytesRead == 0) {
                this.headerBytesRead = 8;
                this.atomHeader.setPosition(0);
                this.atomSize = this.atomHeader.readUnsignedInt();
                this.atomType = this.atomHeader.readInt();
            }
            toReadableAtomName(this.atomType);
            long j10 = this.atomSize;
            if (j10 == 1) {
                extractorInput.readFully(this.atomHeader.data, 8, 8);
                this.headerBytesRead += 8;
                this.atomSize = this.atomHeader.readUnsignedLongToLong();
            } else if (j10 == 0) {
                this.atomSize = (extractorInput.getLength() - extractorInput.getPosition()) + ((long) this.headerBytesRead);
            }
            if (this.atomSize < this.headerBytesRead) {
                throw new ParserException("Invalid atom size type: " + toReadableAtomName(this.atomType) + " size: " + this.atomSize + " headerBytesRead: " + this.headerBytesRead);
            }
            if (parseContainerAtom(this.atomType)) {
                long position = (extractorInput.getPosition() + this.atomSize) - ((long) this.headerBytesRead);
                this.containers.add(new Atom.ContainerAtom(this.atomType, position));
                if (this.atomSize == this.headerBytesRead) {
                    onAtomRead(position);
                    return;
                } else {
                    this.currentState = 1;
                    this.headerBytesRead = 0;
                    return;
                }
            }
            if (!parseLeafAtom(this.atomType)) {
                this.atomData = null;
                this.currentState = 2;
            } else {
                ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.atomSize);
                this.atomData = parsableByteArray;
                System.arraycopy(this.atomHeader.data, 0, parsableByteArray.data, 0, 8);
                this.currentState = 2;
            }
        } catch (IOException e10) {
            String message = e10.getMessage();
            if (message == null || message.isEmpty()) {
                message = "IOException readAtomHeader atomType: " + toReadableAtomName(this.atomType) + " size: " + this.atomSize + " headerBytesRead: " + this.headerBytesRead;
            }
            throw new IOException(message);
        } catch (InterruptedException e11) {
            String message2 = e11.getMessage();
            if (message2 == null || message2.isEmpty()) {
                message2 = "InterruptedException readAtomHeader atomType: " + toReadableAtomName(this.atomType) + " size: " + this.atomSize + " headerBytesRead: " + this.headerBytesRead;
            }
            throw new IOException(message2);
        }
    }

    private String toReadableAtomName(int i10) {
        return String.valueOf(new char[]{(char) ((i10 >> 24) & 255), (char) ((i10 >> 16) & 255), (char) ((i10 >> 8) & 255), (char) (i10 & 255)});
    }

    public void extractSinfs(MediaAssetInfo mediaAssetInfo) throws InterruptedException, IOException {
        DataSpec dataSpec = new DataSpec(Uri.fromFile(this.assetFile));
        FileDataSource fileDataSource = new FileDataSource();
        try {
            try {
                fileDataSource.open(dataSpec);
                this.containers = new Stack<>();
                this.sinf1 = new byte[0];
                this.sinf2 = new byte[0];
                this.sinfs1 = new SparseArray<>();
                this.sinfs2 = new SparseArray<>();
                DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(fileDataSource, 0L, this.assetFile.length());
                if (isMp4(defaultExtractorInput)) {
                    this.currentState = 1;
                    this.atomHeader = new ParsableByteArray(16);
                    while (true) {
                        int i10 = this.currentState;
                        if (i10 == 3) {
                            break;
                        }
                        if (i10 == 1) {
                            readAtomHeader(defaultExtractorInput);
                        } else if (i10 == 2) {
                            readAtom(defaultExtractorInput);
                        }
                    }
                    int size = this.sinfs1.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        int iKeyAt = this.sinfs1.keyAt(i11);
                        byte[] bArr = this.sinfs1.get(iKeyAt);
                        byte[] bArr2 = this.sinfs2.get(iKeyAt);
                        mediaAssetInfo.addSinf(iKeyAt, bArr, bArr2);
                        if (bArr != null && bArr.length > 0 && bArr2 != null && bArr2.length > 0) {
                            mediaAssetInfo.setProtectionType(3);
                        } else if (bArr != null && bArr.length > 0) {
                            mediaAssetInfo.setProtectionType(6);
                        }
                    }
                } else if (!hasExtractor(defaultExtractorInput)) {
                    throw new IOException("Invalid FileFormat");
                }
                fileDataSource.close();
            } catch (IOException e10) {
                String message = e10.getMessage();
                if (message == null || message.isEmpty()) {
                    message = "IOException extractSinfs storeId: " + mediaAssetInfo.getStoreId();
                }
                throw new IOException(message);
            } catch (InterruptedException e11) {
                String message2 = e11.getMessage();
                if (message2 == null || message2.isEmpty()) {
                    message2 = "InterruptedException extractSinfs storeId: " + mediaAssetInfo.getStoreId();
                }
                throw new InterruptedException(message2);
            }
        } catch (Throwable th2) {
            fileDataSource.close();
            throw th2;
        }
    }
}
