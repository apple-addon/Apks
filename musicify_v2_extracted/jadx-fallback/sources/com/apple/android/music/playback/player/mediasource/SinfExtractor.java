package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SinfExtractor {
    private static final int ATOM_TYPE_UUID = 0;
    private static final int OFFSET_DRMI = 86;
    private static final int OFFSET_DRMS = 36;
    private static final int OFFSET_DRMT = 46;
    private static final int OFFSET_P608 = 16;
    private static final int SCHEME_TYPE_ITUNES = 0;
    private static final int STATE_COMPLETE = 3;
    private static final int STATE_READ_ATOM = 2;
    private static final int STATE_READ_HEADER = 1;
    private static final java.lang.String TAG = "SinfExtractor";
    private final java.io.File assetFile;
    private com.google.android.exoplayer2.util.ParsableByteArray atomData;
    private com.google.android.exoplayer2.util.ParsableByteArray atomHeader;
    private long atomSize;
    private int atomType;
    private java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom> containers;
    private int currentState;
    private int headerBytesRead;
    private byte[] sinf1;
    private byte[] sinf2;
    private android.util.SparseArray<byte[]> sinfs1;
    private android.util.SparseArray<byte[]> sinfs2;

    static {
            java.lang.String r0 = "UUID"
            int r0 = com.google.android.exoplayer2.util.Util.getIntegerCodeForString(r0)
            com.apple.android.music.playback.player.mediasource.SinfExtractor.ATOM_TYPE_UUID = r0
            java.lang.String r0 = "itun"
            int r0 = com.google.android.exoplayer2.util.Util.getIntegerCodeForString(r0)
            com.apple.android.music.playback.player.mediasource.SinfExtractor.SCHEME_TYPE_ITUNES = r0
            return
    }

    public SinfExtractor(java.io.File r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.headerBytesRead = r0
            r1.assetFile = r2
            return
    }

    private static boolean canHandleStream(com.google.android.exoplayer2.extractor.Extractor r0, com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            boolean r0 = r0.sniff(r1)     // Catch: java.lang.InterruptedException -> L5 java.io.IOException -> Ld
            return r0
        L5:
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException
            java.lang.String r1 = "InterruptedException canHandleStream"
            r0.<init>(r1)
            throw r0
        Ld:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "IOException canHandleStream"
            r0.<init>(r1)
            throw r0
    }

    private static boolean hasExtractor(com.google.android.exoplayer2.extractor.ExtractorInput r6) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r0 = new com.google.android.exoplayer2.extractor.DefaultExtractorsFactory
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r0 = r0.setMp3ExtractorFlags(r1)
            com.google.android.exoplayer2.extractor.Extractor[] r0 = r0.mo2createExtractors()
            int r2 = r0.length
            r3 = 0
            r4 = r3
        L11:
            if (r4 >= r2) goto L22
            r5 = r0[r4]
            r6.resetPeekPosition()
            boolean r5 = canHandleStream(r5, r6)
            if (r5 == 0) goto L1f
            return r1
        L1f:
            int r4 = r4 + 1
            goto L11
        L22:
            return r3
    }

    private static boolean isDrmAtom(int r1) {
            r0 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r1 == r0) goto L17
            r0 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r1 == r0) goto L17
            r0 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r1 == r0) goto L17
            r0 = 1882599480(0x70363038, float:2.2553826E29)
            if (r1 != r0) goto L15
            goto L17
        L15:
            r1 = 0
            return r1
        L17:
            r1 = 1
            return r1
    }

    private static boolean isMp4(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor r0 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor     // Catch: java.lang.InterruptedException -> La java.io.IOException -> L12
            r0.<init>()     // Catch: java.lang.InterruptedException -> La java.io.IOException -> L12
            boolean r1 = r0.sniff(r1)     // Catch: java.lang.InterruptedException -> La java.io.IOException -> L12
            return r1
        La:
            java.io.InterruptedIOException r1 = new java.io.InterruptedIOException
            java.lang.String r0 = "InterruptedException isMp4"
            r1.<init>(r0)
            throw r1
        L12:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = "IOException isMp4"
            r1.<init>(r0)
            throw r1
    }

    private static boolean isValidSinf(com.google.android.exoplayer2.util.ParsableByteArray r5, int r6, int r7) {
            int r0 = r6 + 8
        L2:
            int r1 = r0 - r6
            r2 = 0
            if (r1 >= r7) goto L28
            r5.setPosition(r0)
            int r1 = r5.readInt()
            int r3 = r5.readInt()
            r4 = 1935894637(0x7363686d, float:1.8017111E31)
            if (r3 != r4) goto L26
            r6 = 4
            r5.skipBytes(r6)
            int r5 = r5.readInt()
            int r6 = com.apple.android.music.playback.player.mediasource.SinfExtractor.SCHEME_TYPE_ITUNES
            if (r5 != r6) goto L25
            r5 = 1
            return r5
        L25:
            return r2
        L26:
            int r0 = r0 + r1
            goto L2
        L28:
            return r2
    }

    private void onAtomRead(long r6) {
            r5 = this;
        L0:
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r5.containers
            boolean r0 = r0.isEmpty()
            r1 = 3
            r2 = 0
            if (r0 != 0) goto L7e
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r5.containers
            java.lang.Object r0 = r0.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            long r3 = r0.endPosition
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 != 0) goto L7e
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r5.containers
            java.lang.Object r0 = r0.pop()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r0 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r0
            int r3 = r0.type
            r4 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r3 != r4) goto L2f
            r5.currentState = r1
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r5.containers
            r1.clear()
            goto L42
        L2f:
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r5.containers
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L42
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r5.containers
            java.lang.Object r1 = r1.peek()
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r1 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r1
            r1.add(r0)
        L42:
            int r1 = r0.type
            r3 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r1 != r3) goto L54
            r1 = 1937011556(0x73747364, float:1.9367383E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = r0.getLeafAtomOfType(r1)
            r5.parseStsdAtom(r0)
            goto L0
        L54:
            r3 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 != r3) goto L0
            r1 = 1953196132(0x746b6864, float:7.46037E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = r0.getLeafAtomOfType(r1)
            int r0 = r5.parseTkHdAtom(r0)
            byte[] r1 = r5.sinf1
            int r3 = r1.length
            if (r3 <= 0) goto L75
            android.util.SparseArray<byte[]> r3 = r5.sinfs1
            r3.put(r0, r1)
            android.util.SparseArray<byte[]> r1 = r5.sinfs2
            byte[] r3 = r5.sinf2
            r1.put(r0, r3)
        L75:
            byte[] r0 = new byte[r2]
            r5.sinf1 = r0
            byte[] r0 = new byte[r2]
            r5.sinf2 = r0
            goto L0
        L7e:
            int r6 = r5.currentState
            if (r6 == r1) goto L87
            r6 = 1
            r5.currentState = r6
            r5.headerBytesRead = r2
        L87:
            return
    }

    private static boolean parseContainerAtom(int r1) {
            r0 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r1 == r0) goto L1c
            r0 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 == r0) goto L1c
            r0 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r1 == r0) goto L1c
            r0 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r1 == r0) goto L1c
            r0 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r1 != r0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            return r1
        L1c:
            r1 = 1
            return r1
    }

    private void parseDrmAtom(com.google.android.exoplayer2.util.ParsableByteArray r5, int r6, int r7, int r8) {
            r4 = this;
            int r8 = r8 + r6
        L1:
            int r0 = r8 - r6
            if (r0 >= r7) goto L40
            r5.setPosition(r8)
            int r0 = r5.readInt()
            int r1 = r5.readInt()
            r4.toReadableAtomName(r1)
            r2 = 1936289382(0x73696e66, float:1.8494329E31)
            r3 = 0
            if (r1 != r2) goto L2d
            boolean r2 = isValidSinf(r5, r8, r0)
            if (r2 == 0) goto L2d
            byte[] r1 = new byte[r0]
            r4.sinf1 = r1
            r5.setPosition(r8)
            byte[] r1 = r4.sinf1
            int r2 = r1.length
            r5.readBytes(r1, r3, r2)
            goto L3e
        L2d:
            int r2 = com.apple.android.music.playback.player.mediasource.SinfExtractor.ATOM_TYPE_UUID
            if (r1 != r2) goto L3e
            byte[] r1 = new byte[r0]
            r4.sinf2 = r1
            r5.setPosition(r8)
            byte[] r1 = r4.sinf2
            int r2 = r1.length
            r5.readBytes(r1, r3, r2)
        L3e:
            int r8 = r8 + r0
            goto L1
        L40:
            return
    }

    private static boolean parseLeafAtom(int r1) {
            r0 = 1953196132(0x746b6864, float:7.46037E31)
            if (r1 == r0) goto Ld
            r0 = 1937011556(0x73747364, float:1.9367383E31)
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    private void parseStsdAtom(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r7) {
            r6 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r7.data
            r0 = 12
            r7.setPosition(r0)
            int r0 = r7.readInt()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L51
            int r2 = r7.getPosition()
            int r3 = r7.readInt()
            int r4 = r7.readInt()
            r6.toReadableAtomName(r4)
            boolean r5 = isDrmAtom(r4)
            if (r5 == 0) goto L4e
            r5 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r4 != r5) goto L2e
            r4 = 36
            r6.parseDrmAtom(r7, r2, r3, r4)
            goto L4e
        L2e:
            r5 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r4 != r5) goto L39
            r4 = 86
            r6.parseDrmAtom(r7, r2, r3, r4)
            goto L4e
        L39:
            r5 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r4 != r5) goto L44
            r4 = 46
            r6.parseDrmAtom(r7, r2, r3, r4)
            goto L4e
        L44:
            r5 = 1882599480(0x70363038, float:2.2553826E29)
            if (r4 != r5) goto L4e
            r4 = 16
            r6.parseDrmAtom(r7, r2, r3, r4)
        L4e:
            int r1 = r1 + 1
            goto Lc
        L51:
            return
    }

    private int parseTkHdAtom(com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom r2) {
            r1 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r2.data
            r2 = 8
            r1.setPosition(r2)
            int r0 = r1.readInt()
            int r0 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r0)
            if (r0 != 0) goto L12
            goto L14
        L12:
            r2 = 16
        L14:
            r1.skipBytes(r2)
            int r1 = r1.readInt()
            return r1
    }

    private void readAtom(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            java.lang.String r0 = " headerBytesRead: "
            java.lang.String r1 = " size: "
            long r2 = r8.atomSize     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            int r4 = r8.headerBytesRead     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            long r4 = (long) r4     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            long r2 = r2 - r4
            long r4 = r9.getPosition()     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            long r4 = r4 + r2
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r8.atomData     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            if (r6 == 0) goto L3c
            byte[] r6 = r6.data     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            int r7 = r8.headerBytesRead     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            int r2 = (int) r2     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            r9.readFully(r6, r7, r2)     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r9 = r8.containers     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            boolean r9 = r9.isEmpty()     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            if (r9 != 0) goto L40
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r9 = r8.containers     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            java.lang.Object r9 = r9.peek()     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r9 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r9     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            int r3 = r8.atomType     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r8.atomData     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            r2.<init>(r3, r6)     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            r9.add(r2)     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            goto L40
        L38:
            r9 = move-exception
            goto L44
        L3a:
            r9 = move-exception
            goto L7a
        L3c:
            int r2 = (int) r2     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            r9.skipFully(r2)     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
        L40:
            r8.onAtomRead(r4)     // Catch: java.lang.InterruptedException -> L38 java.io.IOException -> L3a
            return
        L44:
            java.lang.String r9 = r9.getMessage()
            if (r9 == 0) goto L50
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L74
        L50:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "InterruptedException readAtom atomType: "
            r9.<init>(r2)
            int r2 = r8.atomType
            java.lang.String r2 = r8.toReadableAtomName(r2)
            r9.append(r2)
            r9.append(r1)
            long r1 = r8.atomSize
            r9.append(r1)
            r9.append(r0)
            int r8 = r8.headerBytesRead
            r9.append(r8)
            java.lang.String r9 = r9.toString()
        L74:
            java.lang.InterruptedException r8 = new java.lang.InterruptedException
            r8.<init>(r9)
            throw r8
        L7a:
            java.lang.String r9 = r9.getMessage()
            if (r9 == 0) goto L86
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto Laa
        L86:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "IOException readAtom atomType: "
            r9.<init>(r2)
            int r2 = r8.atomType
            java.lang.String r2 = r8.toReadableAtomName(r2)
            r9.append(r2)
            r9.append(r1)
            long r1 = r8.atomSize
            r9.append(r1)
            r9.append(r0)
            int r8 = r8.headerBytesRead
            r9.append(r8)
            java.lang.String r9 = r9.toString()
        Laa:
            java.io.IOException r8 = new java.io.IOException
            r8.<init>(r9)
            throw r8
    }

    private void readAtomHeader(com.google.android.exoplayer2.extractor.ExtractorInput r11) throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            java.lang.String r0 = " headerBytesRead: "
            java.lang.String r1 = " size: "
            java.lang.String r2 = "Invalid atom size type: "
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            byte[] r3 = r3.data     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r4 = 0
            r5 = 8
            r11.read(r3, r4, r5)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            if (r3 != 0) goto L32
            r10.headerBytesRead = r5     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.setPosition(r4)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r6 = r3.readUnsignedInt()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.atomSize = r6     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = r3.readInt()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.atomType = r3     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            goto L32
        L2c:
            r11 = move-exception
            goto Lf1
        L2f:
            r11 = move-exception
            goto L127
        L32:
            int r3 = r10.atomType     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.toReadableAtomName(r3)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r6 = r10.atomSize     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r8 = 1
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto L54
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            byte[] r3 = r3.data     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r11.readFully(r3, r5, r5)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = r3 + r5
            r10.headerBytesRead = r3     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r6 = r3.readUnsignedLongToLong()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.atomSize = r6     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            goto L69
        L54:
            r8 = 0
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto L69
            long r6 = r11.getLength()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r8 = r11.getPosition()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r6 = r6 - r8
            int r3 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r8 = (long) r3     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r6 = r6 + r8
            r10.atomSize = r6     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
        L69:
            long r6 = r10.atomSize     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r8 = (long) r3     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 < 0) goto Lc9
            int r2 = r10.atomType     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            boolean r2 = parseContainerAtom(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            if (r2 == 0) goto La4
            long r2 = r11.getPosition()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r5 = r10.atomSize     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r2 = r2 + r5
            int r11 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r5 = (long) r11     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r2 = r2 - r5
            java.util.Stack<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r11 = r10.containers     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r5 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r6 = r10.atomType     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r5.<init>(r6, r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r11.add(r5)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r5 = r10.atomSize     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r11 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r7 = (long) r11     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 != 0) goto L9e
            r10.onAtomRead(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            return
        L9e:
            r11 = 1
            r10.currentState = r11     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.headerBytesRead = r4     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            return
        La4:
            int r11 = r10.atomType     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            boolean r11 = parseLeafAtom(r11)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r2 = 2
            if (r11 == 0) goto Lc3
            com.google.android.exoplayer2.util.ParsableByteArray r11 = new com.google.android.exoplayer2.util.ParsableByteArray     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r6 = r10.atomSize     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r3 = (int) r6     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r11.<init>(r3)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.atomData = r11     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            byte[] r3 = r3.data     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            byte[] r11 = r11.data     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            java.lang.System.arraycopy(r3, r4, r11, r4, r5)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.currentState = r2     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            return
        Lc3:
            r11 = 0
            r10.atomData = r11     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r10.currentState = r2     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            return
        Lc9:
            com.google.android.exoplayer2.ParserException r11 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.<init>(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r2 = r10.atomType     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            java.lang.String r2 = r10.toReadableAtomName(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.append(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.append(r1)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            long r4 = r10.atomSize     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.append(r4)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.append(r0)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            int r2 = r10.headerBytesRead     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r3.append(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            java.lang.String r2 = r3.toString()     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            r11.<init>(r2)     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
            throw r11     // Catch: java.lang.InterruptedException -> L2c java.io.IOException -> L2f
        Lf1:
            java.lang.String r11 = r11.getMessage()
            if (r11 == 0) goto Lfd
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L121
        Lfd:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "InterruptedException readAtomHeader atomType: "
            r11.<init>(r2)
            int r2 = r10.atomType
            java.lang.String r2 = r10.toReadableAtomName(r2)
            r11.append(r2)
            r11.append(r1)
            long r1 = r10.atomSize
            r11.append(r1)
            r11.append(r0)
            int r10 = r10.headerBytesRead
            r11.append(r10)
            java.lang.String r11 = r11.toString()
        L121:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r11)
            throw r10
        L127:
            java.lang.String r11 = r11.getMessage()
            if (r11 == 0) goto L133
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L157
        L133:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "IOException readAtomHeader atomType: "
            r11.<init>(r2)
            int r2 = r10.atomType
            java.lang.String r2 = r10.toReadableAtomName(r2)
            r11.append(r2)
            r11.append(r1)
            long r1 = r10.atomSize
            r11.append(r1)
            r11.append(r0)
            int r10 = r10.headerBytesRead
            r11.append(r10)
            java.lang.String r11 = r11.toString()
        L157:
            java.io.IOException r10 = new java.io.IOException
            r10.<init>(r11)
            throw r10
    }

    private java.lang.String toReadableAtomName(int r5) {
            r4 = this;
            int r4 = r5 >> 24
            r4 = r4 & 255(0xff, float:3.57E-43)
            char r4 = (char) r4
            int r0 = r5 >> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            char r0 = (char) r0
            int r1 = r5 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r5 = r5 & 255(0xff, float:3.57E-43)
            char r5 = (char) r5
            r2 = 4
            char[] r2 = new char[r2]
            r3 = 0
            r2[r3] = r4
            r4 = 1
            r2[r4] = r0
            r4 = 2
            r2[r4] = r1
            r4 = 3
            r2[r4] = r5
            java.lang.String r4 = java.lang.String.valueOf(r2)
            return r4
    }

    public void extractSinfs(com.apple.android.music.playback.model.MediaAssetInfo r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            java.io.File r1 = r8.assetFile
            android.net.Uri r1 = android.net.Uri.fromFile(r1)
            r0.<init>(r1)
            com.google.android.exoplayer2.upstream.FileDataSource r3 = new com.google.android.exoplayer2.upstream.FileDataSource
            r3.<init>()
            r3.open(r0)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            java.util.Stack r0 = new java.util.Stack     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r0.<init>()     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r8.containers = r0     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r0 = 0
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r8.sinf1 = r1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r8.sinf2 = r1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            android.util.SparseArray r1 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r1.<init>()     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r8.sinfs1 = r1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            android.util.SparseArray r1 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r1.<init>()     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r8.sinfs2 = r1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r2 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            java.io.File r1 = r8.assetFile     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            long r6 = r1.length()     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r4 = 0
            r2.<init>(r3, r4, r6)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            boolean r1 = isMp4(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            if (r1 == 0) goto La9
            r1 = 1
            r8.currentState = r1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            com.google.android.exoplayer2.util.ParsableByteArray r4 = new com.google.android.exoplayer2.util.ParsableByteArray     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r5 = 16
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r8.atomHeader = r4     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
        L50:
            int r4 = r8.currentState     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r5 = 3
            if (r4 == r5) goto L6e
            if (r4 == r1) goto L6a
            r5 = 2
            if (r4 == r5) goto L5b
            goto L50
        L5b:
            r8.readAtom(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            goto L50
        L5f:
            r0 = move-exception
            r8 = r0
            goto L109
        L63:
            r0 = move-exception
            r8 = r0
            goto Lbb
        L66:
            r0 = move-exception
            r8 = r0
            goto Le2
        L6a:
            r8.readAtomHeader(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            goto L50
        L6e:
            android.util.SparseArray<byte[]> r1 = r8.sinfs1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
        L74:
            if (r0 >= r1) goto Laf
            android.util.SparseArray<byte[]> r2 = r8.sinfs1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            int r2 = r2.keyAt(r0)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            android.util.SparseArray<byte[]> r4 = r8.sinfs1     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            byte[] r4 = (byte[]) r4     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            android.util.SparseArray<byte[]> r6 = r8.sinfs2     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            java.lang.Object r6 = r6.get(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            byte[] r6 = (byte[]) r6     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            r9.addSinf(r2, r4, r6)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            if (r4 == 0) goto L9d
            int r2 = r4.length     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            if (r2 <= 0) goto L9d
            if (r6 == 0) goto L9d
            int r2 = r6.length     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            if (r2 <= 0) goto L9d
            r9.setProtectionType(r5)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            goto La6
        L9d:
            if (r4 == 0) goto La6
            int r2 = r4.length     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            if (r2 <= 0) goto La6
            r2 = 6
            r9.setProtectionType(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
        La6:
            int r0 = r0 + 1
            goto L74
        La9:
            boolean r8 = hasExtractor(r2)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            if (r8 == 0) goto Lb3
        Laf:
            r3.close()
            return
        Lb3:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            java.lang.String r0 = "Invalid FileFormat"
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
            throw r8     // Catch: java.lang.Throwable -> L5f java.lang.InterruptedException -> L63 java.io.IOException -> L66
        Lbb:
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L5f
            if (r8 == 0) goto Lc7
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto Ldc
        Lc7:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r8.<init>()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "InterruptedException extractSinfs storeId: "
            r8.append(r0)     // Catch: java.lang.Throwable -> L5f
            long r0 = r9.getStoreId()     // Catch: java.lang.Throwable -> L5f
            r8.append(r0)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L5f
        Ldc:
            java.lang.InterruptedException r9 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L5f
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L5f
            throw r9     // Catch: java.lang.Throwable -> L5f
        Le2:
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L5f
            if (r8 == 0) goto Lee
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L103
        Lee:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r8.<init>()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "IOException extractSinfs storeId: "
            r8.append(r0)     // Catch: java.lang.Throwable -> L5f
            long r0 = r9.getStoreId()     // Catch: java.lang.Throwable -> L5f
            r8.append(r0)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L5f
        L103:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L5f
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L5f
            throw r9     // Catch: java.lang.Throwable -> L5f
        L109:
            r3.close()
            throw r8
    }
}
