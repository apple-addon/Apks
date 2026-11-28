package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        for (int i11 : COMPATIBLE_BRANDS) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z10) throws InterruptedException, IOException {
        boolean z11;
        int i10;
        long length = extractorInput.getLength();
        long j10 = -1;
        int i11 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j11 = 4096;
        if (i11 != 0 && length <= 4096) {
            j11 = length;
        }
        int i12 = (int) j11;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i13 = 0;
        int i14 = 0;
        boolean z12 = false;
        while (true) {
            if (i14 < i12) {
                parsableByteArray.reset(8);
                extractorInput.peekFully(parsableByteArray.data, i13, 8);
                long unsignedInt = parsableByteArray.readUnsignedInt();
                int i15 = parsableByteArray.readInt();
                if (unsignedInt == 1) {
                    extractorInput.peekFully(parsableByteArray.data, 8, 8);
                    parsableByteArray.setLimit(16);
                    i10 = 16;
                    unsignedInt = parsableByteArray.readLong();
                } else {
                    if (unsignedInt == 0) {
                        long length2 = extractorInput.getLength();
                        if (length2 != j10) {
                            unsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                        }
                    }
                    i10 = 8;
                }
                long j12 = i10;
                if (unsignedInt < j12) {
                    return i13;
                }
                int i16 = i14 + i10;
                boolean z13 = i13;
                if (i15 == 1836019574) {
                    i12 += (int) unsignedInt;
                    if (i11 != 0 && i12 > length) {
                        i12 = (int) length;
                    }
                    i14 = i16;
                    i13 = z13 ? 1 : 0;
                    j10 = -1;
                } else {
                    if (i15 == 1836019558 || i15 == 1836475768) {
                        z11 = true;
                        return z12 && z10 == z11;
                    }
                    int i17 = i11;
                    if ((((long) i16) + unsignedInt) - j12 < i12) {
                        int i18 = (int) (unsignedInt - j12);
                        i14 = i16 + i18;
                        if (i15 == 1718909296) {
                            if (i18 < 8) {
                                return z13;
                            }
                            parsableByteArray.reset(i18);
                            extractorInput.peekFully(parsableByteArray.data, z13 ? 1 : 0, i18);
                            int i19 = i18 / 4;
                            for (int i20 = 0; i20 < i19; i20++) {
                                if (i20 != 1) {
                                    if (isCompatibleBrand(parsableByteArray.readInt())) {
                                        z12 = true;
                                        break;
                                    }
                                } else {
                                    parsableByteArray.skipBytes(4);
                                }
                            }
                            if (!z12) {
                                return false;
                            }
                        } else if (i18 != 0) {
                            extractorInput.advancePeekPosition(i18);
                        }
                        i11 = i17;
                        j10 = -1;
                        i13 = 0;
                    }
                }
            }
            z11 = false;
            if (z12) {
                return false;
            }
        }
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, false);
    }
}
