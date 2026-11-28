package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseAssetFileProcessor {
    private static final int STATE_COMPLETE = 4;
    private static final int STATE_READ_ATOM = 2;
    private static final int STATE_READ_HEADER = 1;
    private final java.io.File assetFile;
    private com.google.android.exoplayer2.util.ParsableByteArray atomHeader;
    private long atomSize;
    private int atomType;
    private int currentState;
    private java.util.Map<java.lang.Integer, byte[]> dpInfos;
    private int headerBytesRead;
    private java.io.RandomAccessFile input;
    private long moovEndPos;
    private com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom mvhdAtom;
    private java.util.Map<java.lang.Integer, byte[]> pinfs;
    private int trackId;
    private java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom> trakAtoms;

    public PurchaseAssetFileProcessor(java.io.File r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.headerBytesRead = r0
            r1.assetFile = r2
            return
    }

    private void addAtomToCurrentTrak(com.google.android.exoplayer2.extractor.mp4.Atom r4, int... r5) throws com.google.android.exoplayer2.ParserException {
            r3 = this;
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r0 = r3.trakAtoms
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r3 = r3.trakAtoms
            r0 = 1
            java.lang.Object r3 = J3.C1366x.b(r0, r3)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r3
            int r0 = r5.length
            r1 = 0
        L13:
            if (r1 >= r0) goto L28
            r2 = r5[r1]
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = r3.getContainerAtomOfType(r2)
            if (r3 == 0) goto L20
            int r1 = r1 + 1
            goto L13
        L20:
            com.google.android.exoplayer2.ParserException r3 = new com.google.android.exoplayer2.ParserException
            java.lang.String r4 = "Invalid atom structure"
            r3.<init>(r4)
            throw r3
        L28:
            boolean r5 = r4 instanceof com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom
            if (r5 == 0) goto L32
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = (com.google.android.exoplayer2.extractor.mp4.Atom.LeafAtom) r4
            r3.add(r4)
            return
        L32:
            boolean r5 = r4 instanceof com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom
            if (r5 == 0) goto L3b
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r4 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r4
            r3.add(r4)
        L3b:
            return
        L3c:
            com.google.android.exoplayer2.ParserException r3 = new com.google.android.exoplayer2.ParserException
            java.lang.String r4 = "No valid trak atoms"
            r3.<init>(r4)
            throw r3
    }

    private static int convertDrmAtom(int r1) {
            r0 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r1 != r0) goto L9
            r1 = 1836069985(0x6d703461, float:4.6462328E27)
            return r1
        L9:
            r0 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r1 != r0) goto L12
            r1 = 1635148593(0x61766331, float:2.840654E20)
            return r1
        L12:
            r0 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r1 != r0) goto L1b
            r1 = 1954034535(0x74783367, float:7.865797E31)
            return r1
        L1b:
            r0 = 1882599480(0x70363038, float:2.2553826E29)
            if (r1 != r0) goto L23
            r1 = 1664495672(0x63363038, float:3.360782E21)
        L23:
            return r1
    }

    private static int convertTrackType(int r2) {
            r0 = 2
            if (r2 == r0) goto L9
            r1 = 3
            if (r2 == r1) goto L8
            r2 = 0
            return r2
        L8:
            return r0
        L9:
            r2 = 1
            return r2
    }

    private static boolean isSampleTableAtom(int r1) {
            r0 = 1937011556(0x73747364, float:1.9367383E31)
            if (r1 == r0) goto L30
            r0 = 1937011827(0x73747473, float:1.9367711E31)
            if (r1 == r0) goto L30
            r0 = 1937011555(0x73747363, float:1.9367382E31)
            if (r1 == r0) goto L30
            r0 = 1937011578(0x7374737a, float:1.936741E31)
            if (r1 == r0) goto L30
            r0 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r1 == r0) goto L30
            r0 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r1 == r0) goto L30
            r0 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r1 == r0) goto L30
            r0 = 1937011571(0x73747373, float:1.9367401E31)
            if (r1 == r0) goto L30
            r0 = 1668576371(0x63747473, float:4.5093966E21)
            if (r1 != r0) goto L2e
            goto L30
        L2e:
            r1 = 0
            return r1
        L30:
            r1 = 1
            return r1
    }

    private static int parseTkHdAtom(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            r0 = 8
            r2.setPosition(r0)
            int r1 = r2.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r1)
            if (r1 != 0) goto L10
            goto L12
        L10:
            r0 = 16
        L12:
            r2.skipBytes(r0)
            int r2 = r2.readInt()
            return r2
    }

    private void processDrmAtom(int r17, int r18, long r19, int r21) throws java.io.IOException {
            r16 = this;
            r0 = r16
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2 = 8
            r1.<init>(r2)
            r3 = r18
            long r3 = (long) r3
            long r3 = r19 + r3
            r5 = r21
            long r5 = (long) r5
            long r5 = r19 + r5
            r7 = -1
            r9 = 0
            r10 = r9
            r11 = r10
        L18:
            int r12 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r12 >= 0) goto L46
            java.io.RandomAccessFile r12 = r0.input
            r12.seek(r5)
            r1.setPosition(r9)
            java.io.RandomAccessFile r12 = r0.input
            byte[] r13 = r1.data
            r12.readFully(r13, r9, r2)
            int r12 = r1.readInt()
            int r13 = r1.readInt()
            r14 = 1936289382(0x73696e66, float:1.8494329E31)
            if (r13 != r14) goto L3b
            r7 = r5
            r10 = r12
            goto L42
        L3b:
            int r15 = com.apple.android.music.playback.util.Mp4Util.ATOM_TYPE_FREE
            if (r13 != r15) goto L42
            if (r11 != r14) goto L42
            int r10 = r10 + r12
        L42:
            long r11 = (long) r12
            long r5 = r5 + r11
            r11 = r13
            goto L18
        L46:
            int r1 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r1 > 0) goto L4b
            goto L5f
        L4b:
            java.util.Map<java.lang.Integer, byte[]> r1 = r0.pinfs
            int r2 = r0.trackId
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            byte[] r1 = (byte[]) r1
            if (r1 != 0) goto L5c
            goto L5f
        L5c:
            int r2 = r1.length
            if (r2 <= r10) goto L60
        L5f:
            return
        L60:
            java.io.RandomAccessFile r2 = r0.input
            r2.seek(r7)
            java.io.RandomAccessFile r2 = r0.input
            r2.write(r1)
            int r2 = r1.length
            if (r2 >= r10) goto L7b
            java.io.RandomAccessFile r2 = r0.input
            int r1 = r1.length
            int r10 = r10 - r1
            r2.writeInt(r10)
            java.io.RandomAccessFile r1 = r0.input
            int r2 = com.apple.android.music.playback.util.Mp4Util.ATOM_TYPE_FREE
            r1.writeInt(r2)
        L7b:
            java.io.RandomAccessFile r1 = r0.input
            r2 = 4
            long r2 = r19 + r2
            r1.seek(r2)
            java.io.RandomAccessFile r0 = r0.input
            int r1 = convertDrmAtom(r17)
            r0.writeInt(r1)
            return
    }

    private void processStSdAtom() throws java.io.IOException {
            r13 = this;
            java.util.Map<java.lang.Integer, byte[]> r0 = r13.pinfs
            int r1 = r13.trackId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L10
            goto L86
        L10:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 8
            r0.<init>(r1)
            java.io.RandomAccessFile r2 = r13.input
            byte[] r3 = r0.data
            r4 = 0
            r2.readFully(r3, r4, r1)
            r2 = 4
            r0.skipBytes(r2)
            int r2 = r0.readInt()
            r3 = r4
        L28:
            if (r3 >= r2) goto L86
            r0.setPosition(r4)
            java.io.RandomAccessFile r5 = r13.input
            byte[] r6 = r0.data
            r5.readFully(r6, r4, r1)
            int r9 = r0.readInt()
            int r8 = r0.readInt()
            java.io.RandomAccessFile r5 = r13.input
            long r5 = r5.getFilePointer()
            r10 = 8
            long r10 = r5 - r10
            boolean r5 = com.apple.android.music.playback.util.Mp4Util.isDrmAtom(r8)
            if (r5 == 0) goto L7a
            r5 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r8 != r5) goto L58
            r12 = 36
            r7 = r13
            r7.processDrmAtom(r8, r9, r10, r12)
            goto L7b
        L58:
            r7 = r13
            r13 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r8 != r13) goto L64
            r12 = 86
            r7.processDrmAtom(r8, r9, r10, r12)
            goto L7b
        L64:
            r13 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r8 != r13) goto L6f
            r12 = 46
            r7.processDrmAtom(r8, r9, r10, r12)
            goto L7b
        L6f:
            r13 = 1882599480(0x70363038, float:2.2553826E29)
            if (r8 != r13) goto L7b
            r12 = 16
            r7.processDrmAtom(r8, r9, r10, r12)
            goto L7b
        L7a:
            r7 = r13
        L7b:
            java.io.RandomAccessFile r13 = r7.input
            long r5 = (long) r9
            long r10 = r10 + r5
            r13.seek(r10)
            int r3 = r3 + 1
            r13 = r7
            goto L28
        L86:
            return
    }

    private void processTracks() throws java.io.IOException {
            r14 = this;
            java.io.RandomAccessFile r0 = r14.input
            java.nio.channels.FileChannel r0 = r0.getChannel()
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r14.trakAtoms
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Ld9
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = (com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom) r3
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r4 = r14.mvhdAtom
            r8 = 1
            r9 = 1
            r5 = 0
            r7 = 0
            com.google.android.exoplayer2.extractor.mp4.Track r2 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseTrak(r3, r4, r5, r7, r8, r9)
            if (r2 == 0) goto Lc
            java.util.Map<java.lang.Integer, byte[]> r4 = r14.dpInfos
            int r5 = r2.f52515id
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r4 = r4.get(r5)
            r6 = r4
            byte[] r6 = (byte[]) r6
            if (r6 != 0) goto L38
            goto Lc
        L38:
            int r4 = r2.type
            int r10 = convertTrackType(r4)
            int r7 = r6.length
            com.apple.android.music.playback.foothill.FootHillContextProviderImpl r4 = new com.apple.android.music.playback.foothill.FootHillContextProviderImpl
            r4.<init>()
            int r13 = r4.contextIdentitifer()
            r5 = 2
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorPtr r4 = com.apple.android.music.renderer.javanative.SVDecryptorFactory.create(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            org.bytedeco.javacpp.IntPointer r5 = new org.bytedeco.javacpp.IntPointer
            r6 = 1
            r5.<init>(r6)
            r5.put(r9)
            r6 = 1835297121(0x6d646961, float:4.4181236E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = r3.getContainerAtomOfType(r6)
            r6 = 1835626086(0x6d696e66, float:4.515217E27)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = r3.getContainerAtomOfType(r6)
            r6 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r3 = r3.getContainerAtomOfType(r6)
            r6 = 0
            com.google.android.exoplayer2.extractor.mp4.TrackSampleTable r2 = com.google.android.exoplayer2.extractor.mp4.AtomParsers.parseStbl(r2, r3, r6)
            int r3 = r2.maximumSize
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocateDirect(r3)
            r6 = 0
            r7 = r6
        L7d:
            int r8 = r2.sampleCount
            if (r7 >= r8) goto Ld2
            java.io.RandomAccessFile r8 = r14.input
            long[] r9 = r2.offsets
            r9 = r9[r7]
            r8.seek(r9)
            java.nio.Buffer r8 = r3.position(r6)
            int[] r9 = r2.sizes
            r9 = r9[r7]
            r8.limit(r9)
            r0.read(r3)
            if (r4 == 0) goto Lc0
            int r8 = r3.position()
            if (r8 <= 0) goto Lc0
            int r8 = r3.position()
            r3.position(r6)
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorNative r9 = r4.get()
            r9.decryptSample(r3, r8, r5)
            int r9 = r5.get()
            if (r9 > r8) goto Lba
            if (r9 <= 0) goto Lba
            r3.position(r9)
            goto Lbd
        Lba:
            r3.position(r8)
        Lbd:
            r5.put(r6)
        Lc0:
            java.io.RandomAccessFile r8 = r14.input
            long[] r9 = r2.offsets
            r9 = r9[r7]
            r8.seek(r9)
            r3.position(r6)
            r0.write(r3)
            int r7 = r7 + 1
            goto L7d
        Ld2:
            if (r4 == 0) goto Lc
            r4.deallocate()
            goto Lc
        Ld9:
            return
    }

    private void readAtom() throws java.io.IOException {
            r8 = this;
            long r0 = r8.atomSize
            int r2 = r8.headerBytesRead
            long r2 = (long) r2
            long r0 = r0 - r2
            java.io.RandomAccessFile r2 = r8.input
            long r2 = r2.getFilePointer()
            long r2 = r2 + r0
            int r0 = r8.atomType
            r1 = 1836019574(0x6d6f6f76, float:4.631354E27)
            r4 = 0
            if (r0 != r1) goto L19
            r8.moovEndPos = r2
            goto Lee
        L19:
            r1 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r0 != r1) goto L2b
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r8.readAtomData()
            r1.<init>(r0, r2)
            r8.mvhdAtom = r1
            goto Lee
        L2b:
            r1 = 1953653099(0x7472616b, float:7.681346E31)
            if (r0 != r1) goto L3c
            java.util.List<com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom> r1 = r8.trakAtoms
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r5 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom
            r5.<init>(r0, r2)
            r1.add(r5)
            goto Lee
        L3c:
            r1 = 1953196132(0x746b6864, float:7.46037E31)
            if (r0 != r1) goto L59
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.readAtomData()
            int r1 = parseTkHdAtom(r0)
            r8.trackId = r1
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r1 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            int r2 = r8.atomType
            r1.<init>(r2, r0)
            int[] r0 = new int[r4]
            r8.addAtomToCurrentTrak(r1, r0)
            goto Lee
        L59:
            r1 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r0 != r1) goto L6a
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r1 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom
            r1.<init>(r0, r2)
            int[] r0 = new int[r4]
            r8.addAtomToCurrentTrak(r1, r0)
            goto Lee
        L6a:
            r5 = 1835296868(0x6d646864, float:4.418049E27)
            if (r0 == r5) goto Lde
            r5 = 1751411826(0x68646c72, float:4.3148E24)
            if (r0 != r5) goto L75
            goto Lde
        L75:
            r5 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r0 != r5) goto L87
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r5 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom
            r5.<init>(r0, r2)
            int[] r0 = new int[]{r1}
            r8.addAtomToCurrentTrak(r5, r0)
            goto Lee
        L87:
            r6 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r0 != r6) goto L99
            com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom r6 = new com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom
            r6.<init>(r0, r2)
            int[] r0 = new int[]{r1, r5}
            r8.addAtomToCurrentTrak(r6, r0)
            goto Lee
        L99:
            r7 = 1937011556(0x73747364, float:1.9367383E31)
            if (r0 != r7) goto Lbf
            java.io.RandomAccessFile r0 = r8.input
            long r2 = r0.getFilePointer()
            r8.processStSdAtom()
            java.io.RandomAccessFile r0 = r8.input
            r0.seek(r2)
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            int r2 = r8.atomType
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r8.readAtomData()
            r0.<init>(r2, r3)
            int[] r1 = new int[]{r1, r5, r6}
            r8.addAtomToCurrentTrak(r0, r1)
            goto Lee
        Lbf:
            boolean r0 = isSampleTableAtom(r0)
            if (r0 == 0) goto Ld8
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r0 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            int r2 = r8.atomType
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r8.readAtomData()
            r0.<init>(r2, r3)
            int[] r1 = new int[]{r1, r5, r6}
            r8.addAtomToCurrentTrak(r0, r1)
            goto Lee
        Ld8:
            java.io.RandomAccessFile r0 = r8.input
            r0.seek(r2)
            goto Lee
        Lde:
            com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom r2 = new com.google.android.exoplayer2.extractor.mp4.Atom$LeafAtom
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r8.readAtomData()
            r2.<init>(r0, r3)
            int[] r0 = new int[]{r1}
            r8.addAtomToCurrentTrak(r2, r0)
        Lee:
            r8.headerBytesRead = r4
            r0 = 1
            r8.currentState = r0
            return
    }

    private com.google.android.exoplayer2.util.ParsableByteArray readAtomData() throws java.io.IOException {
            r7 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            long r1 = r7.atomSize
            int r1 = (int) r1
            r0.<init>(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.atomHeader
            byte[] r1 = r1.data
            byte[] r2 = r0.data
            r3 = 0
            r4 = 8
            java.lang.System.arraycopy(r1, r3, r2, r3, r4)
            java.io.RandomAccessFile r1 = r7.input
            byte[] r2 = r0.data
            long r5 = r7.atomSize
            int r7 = (int) r5
            int r7 = r7 - r4
            r1.readFully(r2, r4, r7)
            return r0
    }

    private void readAtomHeader() throws java.io.IOException {
            r10 = this;
            java.io.RandomAccessFile r0 = r10.input
            long r0 = r0.getFilePointer()
            long r2 = r10.moovEndPos
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L16
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L16
            r0 = 4
            r10.currentState = r0
            return
        L16:
            java.io.RandomAccessFile r2 = r10.input
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader
            byte[] r3 = r3.data
            r6 = 0
            r7 = 8
            r2.readFully(r3, r6, r7)
            int r2 = r10.headerBytesRead
            if (r2 != 0) goto L3d
            r10.headerBytesRead = r7
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            r2.setPosition(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            long r2 = r2.readUnsignedInt()
            r10.atomSize = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            int r2 = r2.readInt()
            r10.atomType = r2
        L3d:
            long r2 = r10.atomSize
            r8 = 1
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 != 0) goto L5c
            java.io.RandomAccessFile r2 = r10.input
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader
            byte[] r3 = r3.data
            r2.readFully(r3, r7, r7)
            int r2 = r10.headerBytesRead
            int r2 = r2 + r7
            r10.headerBytesRead = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            long r2 = r2.readUnsignedLongToLong()
            r10.atomSize = r2
            goto L73
        L5c:
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L73
            java.io.RandomAccessFile r2 = r10.input
            long r2 = r2.length()
            java.io.RandomAccessFile r4 = r10.input
            long r4 = r4.getFilePointer()
            long r2 = r2 - r4
            int r4 = r10.headerBytesRead
            long r4 = (long) r4
            long r2 = r2 + r4
            r10.atomSize = r2
        L73:
            long r2 = r10.atomSize
            int r4 = r10.headerBytesRead
            long r4 = (long) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L96
            int r2 = r10.atomType
            boolean r2 = shouldProcessAtom(r2)
            if (r2 == 0) goto L88
            r0 = 2
            r10.currentState = r0
            return
        L88:
            java.io.RandomAccessFile r2 = r10.input
            long r3 = r10.atomSize
            long r0 = r0 + r3
            r2.seek(r0)
            r10.headerBytesRead = r6
            r0 = 1
            r10.currentState = r0
            return
        L96:
            com.google.android.exoplayer2.ParserException r10 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Invalid atom size"
            r10.<init>(r0)
            throw r10
    }

    private static boolean shouldProcessAtom(int r1) {
            r0 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r1 == r0) goto L5d
            r0 = 1836476516(0x6d766864, float:4.7662196E27)
            if (r1 == r0) goto L5d
            r0 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 == r0) goto L5d
            r0 = 1953196132(0x746b6864, float:7.46037E31)
            if (r1 == r0) goto L5d
            r0 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r1 == r0) goto L5d
            r0 = 1835296868(0x6d646864, float:4.418049E27)
            if (r1 == r0) goto L5d
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            if (r1 == r0) goto L5d
            r0 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r1 == r0) goto L5d
            r0 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r1 == r0) goto L5d
            r0 = 1937011556(0x73747364, float:1.9367383E31)
            if (r1 == r0) goto L5d
            r0 = 1937011827(0x73747473, float:1.9367711E31)
            if (r1 == r0) goto L5d
            r0 = 1937011555(0x73747363, float:1.9367382E31)
            if (r1 == r0) goto L5d
            r0 = 1937011578(0x7374737a, float:1.936741E31)
            if (r1 == r0) goto L5d
            r0 = 1937013298(0x73747a32, float:1.9369489E31)
            if (r1 == r0) goto L5d
            r0 = 1937007471(0x7374636f, float:1.9362445E31)
            if (r1 == r0) goto L5d
            r0 = 1668232756(0x636f3634, float:4.4126776E21)
            if (r1 == r0) goto L5d
            r0 = 1937011571(0x73747373, float:1.9367401E31)
            if (r1 == r0) goto L5d
            r0 = 1668576371(0x63747473, float:4.5093966E21)
            if (r1 != r0) goto L5b
            goto L5d
        L5b:
            r1 = 0
            return r1
        L5d:
            r1 = 1
            return r1
    }

    public void processAsset(java.util.Map<java.lang.Integer, byte[]> r2, java.util.Map<java.lang.Integer, byte[]> r3) throws java.io.IOException {
            r1 = this;
            java.io.File r0 = r1.assetFile
            boolean r0 = r0.exists()
            if (r0 == 0) goto L78
            java.io.File r0 = r1.assetFile
            boolean r0 = r0.canWrite()
            if (r0 == 0) goto L78
            java.io.File r0 = r1.assetFile
            boolean r0 = com.apple.android.music.playback.util.Mp4Util.isMp4(r0)
            if (r0 != 0) goto L19
            goto L78
        L19:
            if (r2 == 0) goto L78
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L22
            goto L78
        L22:
            r1.dpInfos = r2
            r1.pinfs = r3
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3 = 16
            r2.<init>(r3)
            r1.atomHeader = r2
            r2 = 0
            r1.mvhdAtom = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.trakAtoms = r2
            r2 = 0
            r1.moovEndPos = r2
            r0 = 0
            r1.atomType = r0
            r1.atomSize = r2
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L5f
            java.io.File r3 = r1.assetFile     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "rw"
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L5f
            r1.input = r2     // Catch: java.lang.Throwable -> L5f
            r2 = 1
            r1.currentState = r2     // Catch: java.lang.Throwable -> L5f
        L50:
            int r3 = r1.currentState     // Catch: java.lang.Throwable -> L5f
            r0 = 4
            if (r3 == r0) goto L65
            if (r3 == r2) goto L61
            r0 = 2
            if (r3 == r0) goto L5b
            goto L50
        L5b:
            r1.readAtom()     // Catch: java.lang.Throwable -> L5f
            goto L50
        L5f:
            r2 = move-exception
            goto L70
        L61:
            r1.readAtomHeader()     // Catch: java.lang.Throwable -> L5f
            goto L50
        L65:
            r1.processTracks()     // Catch: java.lang.Throwable -> L5f
            java.io.RandomAccessFile r1 = r1.input
            if (r1 == 0) goto L78
            r1.close()     // Catch: java.io.IOException -> L78
            return
        L70:
            java.io.RandomAccessFile r1 = r1.input
            if (r1 == 0) goto L77
            r1.close()     // Catch: java.io.IOException -> L77
        L77:
            throw r2
        L78:
            return
    }
}
