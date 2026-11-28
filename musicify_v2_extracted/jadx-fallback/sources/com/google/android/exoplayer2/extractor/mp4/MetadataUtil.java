package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MetadataUtil {
    private static final java.lang.String LANGUAGE_UNDEFINED = "und";
    private static final java.lang.String MDTA_KEY_ANDROID_CAPTURE_FPS = "com.android.capture.fps";
    private static final int MDTA_TYPE_INDICATOR_FLOAT = 23;
    private static final int PICTURE_TYPE_FRONT_COVER = 3;
    private static final int SHORT_TYPE_ALBUM = 6384738;
    private static final int SHORT_TYPE_ARTIST = 4280916;
    private static final int SHORT_TYPE_COMMENT = 6516084;
    private static final int SHORT_TYPE_COMPOSER_1 = 6516589;
    private static final int SHORT_TYPE_COMPOSER_2 = 7828084;
    private static final int SHORT_TYPE_ENCODER = 7630703;
    private static final int SHORT_TYPE_GENRE = 6776174;
    private static final int SHORT_TYPE_LYRICS = 7108978;
    private static final int SHORT_TYPE_NAME_1 = 7233901;
    private static final int SHORT_TYPE_NAME_2 = 7631467;
    private static final int SHORT_TYPE_YEAR = 6578553;
    static final java.lang.String[] STANDARD_GENRES = null;
    private static final java.lang.String TAG = "MetadataUtil";
    private static final int TYPE_ALBUM_ARTIST = 1631670868;
    private static final int TYPE_COMPILATION = 1668311404;
    private static final int TYPE_COVER_ART = 1668249202;
    private static final int TYPE_DISK_NUMBER = 1684632427;
    private static final int TYPE_GAPLESS_ALBUM = 1885823344;
    private static final int TYPE_GENRE = 1735291493;
    private static final int TYPE_GROUPING = 6779504;
    private static final int TYPE_INTERNAL = 757935405;
    private static final int TYPE_RATING = 1920233063;
    private static final int TYPE_SORT_ALBUM = 1936679276;
    private static final int TYPE_SORT_ALBUM_ARTIST = 1936679265;
    private static final int TYPE_SORT_ARTIST = 1936679282;
    private static final int TYPE_SORT_COMPOSER = 1936679791;
    private static final int TYPE_SORT_TRACK_NAME = 1936682605;
    private static final int TYPE_TEMPO = 1953329263;
    private static final int TYPE_TOP_BYTE_COPYRIGHT = 169;
    private static final int TYPE_TOP_BYTE_REPLACEMENT = 253;
    private static final int TYPE_TRACK_NUMBER = 1953655662;
    private static final int TYPE_TV_SHOW = 1953919848;
    private static final int TYPE_TV_SORT_SHOW = 1936683886;

    static {
            java.lang.String r191 = "Garage Rock"
            java.lang.String r192 = "Psybient"
            java.lang.String r1 = "Blues"
            java.lang.String r2 = "Classic Rock"
            java.lang.String r3 = "Country"
            java.lang.String r4 = "Dance"
            java.lang.String r5 = "Disco"
            java.lang.String r6 = "Funk"
            java.lang.String r7 = "Grunge"
            java.lang.String r8 = "Hip-Hop"
            java.lang.String r9 = "Jazz"
            java.lang.String r10 = "Metal"
            java.lang.String r11 = "New Age"
            java.lang.String r12 = "Oldies"
            java.lang.String r13 = "Other"
            java.lang.String r14 = "Pop"
            java.lang.String r15 = "R&B"
            java.lang.String r16 = "Rap"
            java.lang.String r17 = "Reggae"
            java.lang.String r18 = "Rock"
            java.lang.String r19 = "Techno"
            java.lang.String r20 = "Industrial"
            java.lang.String r21 = "Alternative"
            java.lang.String r22 = "Ska"
            java.lang.String r23 = "Death Metal"
            java.lang.String r24 = "Pranks"
            java.lang.String r25 = "Soundtrack"
            java.lang.String r26 = "Euro-Techno"
            java.lang.String r27 = "Ambient"
            java.lang.String r28 = "Trip-Hop"
            java.lang.String r29 = "Vocal"
            java.lang.String r30 = "Jazz+Funk"
            java.lang.String r31 = "Fusion"
            java.lang.String r32 = "Trance"
            java.lang.String r33 = "Classical"
            java.lang.String r34 = "Instrumental"
            java.lang.String r35 = "Acid"
            java.lang.String r36 = "House"
            java.lang.String r37 = "Game"
            java.lang.String r38 = "Sound Clip"
            java.lang.String r39 = "Gospel"
            java.lang.String r40 = "Noise"
            java.lang.String r41 = "AlternRock"
            java.lang.String r42 = "Bass"
            java.lang.String r43 = "Soul"
            java.lang.String r44 = "Punk"
            java.lang.String r45 = "Space"
            java.lang.String r46 = "Meditative"
            java.lang.String r47 = "Instrumental Pop"
            java.lang.String r48 = "Instrumental Rock"
            java.lang.String r49 = "Ethnic"
            java.lang.String r50 = "Gothic"
            java.lang.String r51 = "Darkwave"
            java.lang.String r52 = "Techno-Industrial"
            java.lang.String r53 = "Electronic"
            java.lang.String r54 = "Pop-Folk"
            java.lang.String r55 = "Eurodance"
            java.lang.String r56 = "Dream"
            java.lang.String r57 = "Southern Rock"
            java.lang.String r58 = "Comedy"
            java.lang.String r59 = "Cult"
            java.lang.String r60 = "Gangsta"
            java.lang.String r61 = "Top 40"
            java.lang.String r62 = "Christian Rap"
            java.lang.String r63 = "Pop/Funk"
            java.lang.String r64 = "Jungle"
            java.lang.String r65 = "Native American"
            java.lang.String r66 = "Cabaret"
            java.lang.String r67 = "New Wave"
            java.lang.String r68 = "Psychadelic"
            java.lang.String r69 = "Rave"
            java.lang.String r70 = "Showtunes"
            java.lang.String r71 = "Trailer"
            java.lang.String r72 = "Lo-Fi"
            java.lang.String r73 = "Tribal"
            java.lang.String r74 = "Acid Punk"
            java.lang.String r75 = "Acid Jazz"
            java.lang.String r76 = "Polka"
            java.lang.String r77 = "Retro"
            java.lang.String r78 = "Musical"
            java.lang.String r79 = "Rock & Roll"
            java.lang.String r80 = "Hard Rock"
            java.lang.String r81 = "Folk"
            java.lang.String r82 = "Folk-Rock"
            java.lang.String r83 = "National Folk"
            java.lang.String r84 = "Swing"
            java.lang.String r85 = "Fast Fusion"
            java.lang.String r86 = "Bebob"
            java.lang.String r87 = "Latin"
            java.lang.String r88 = "Revival"
            java.lang.String r89 = "Celtic"
            java.lang.String r90 = "Bluegrass"
            java.lang.String r91 = "Avantgarde"
            java.lang.String r92 = "Gothic Rock"
            java.lang.String r93 = "Progressive Rock"
            java.lang.String r94 = "Psychedelic Rock"
            java.lang.String r95 = "Symphonic Rock"
            java.lang.String r96 = "Slow Rock"
            java.lang.String r97 = "Big Band"
            java.lang.String r98 = "Chorus"
            java.lang.String r99 = "Easy Listening"
            java.lang.String r100 = "Acoustic"
            java.lang.String r101 = "Humour"
            java.lang.String r102 = "Speech"
            java.lang.String r103 = "Chanson"
            java.lang.String r104 = "Opera"
            java.lang.String r105 = "Chamber Music"
            java.lang.String r106 = "Sonata"
            java.lang.String r107 = "Symphony"
            java.lang.String r108 = "Booty Bass"
            java.lang.String r109 = "Primus"
            java.lang.String r110 = "Porn Groove"
            java.lang.String r111 = "Satire"
            java.lang.String r112 = "Slow Jam"
            java.lang.String r113 = "Club"
            java.lang.String r114 = "Tango"
            java.lang.String r115 = "Samba"
            java.lang.String r116 = "Folklore"
            java.lang.String r117 = "Ballad"
            java.lang.String r118 = "Power Ballad"
            java.lang.String r119 = "Rhythmic Soul"
            java.lang.String r120 = "Freestyle"
            java.lang.String r121 = "Duet"
            java.lang.String r122 = "Punk Rock"
            java.lang.String r123 = "Drum Solo"
            java.lang.String r124 = "A capella"
            java.lang.String r125 = "Euro-House"
            java.lang.String r126 = "Dance Hall"
            java.lang.String r127 = "Goa"
            java.lang.String r128 = "Drum & Bass"
            java.lang.String r129 = "Club-House"
            java.lang.String r130 = "Hardcore"
            java.lang.String r131 = "Terror"
            java.lang.String r132 = "Indie"
            java.lang.String r133 = "BritPop"
            java.lang.String r134 = "Afro-Punk"
            java.lang.String r135 = "Polsk Punk"
            java.lang.String r136 = "Beat"
            java.lang.String r137 = "Christian Gangsta Rap"
            java.lang.String r138 = "Heavy Metal"
            java.lang.String r139 = "Black Metal"
            java.lang.String r140 = "Crossover"
            java.lang.String r141 = "Contemporary Christian"
            java.lang.String r142 = "Christian Rock"
            java.lang.String r143 = "Merengue"
            java.lang.String r144 = "Salsa"
            java.lang.String r145 = "Thrash Metal"
            java.lang.String r146 = "Anime"
            java.lang.String r147 = "Jpop"
            java.lang.String r148 = "Synthpop"
            java.lang.String r149 = "Abstract"
            java.lang.String r150 = "Art Rock"
            java.lang.String r151 = "Baroque"
            java.lang.String r152 = "Bhangra"
            java.lang.String r153 = "Big beat"
            java.lang.String r154 = "Breakbeat"
            java.lang.String r155 = "Chillout"
            java.lang.String r156 = "Downtempo"
            java.lang.String r157 = "Dub"
            java.lang.String r158 = "EBM"
            java.lang.String r159 = "Eclectic"
            java.lang.String r160 = "Electro"
            java.lang.String r161 = "Electroclash"
            java.lang.String r162 = "Emo"
            java.lang.String r163 = "Experimental"
            java.lang.String r164 = "Garage"
            java.lang.String r165 = "Global"
            java.lang.String r166 = "IDM"
            java.lang.String r167 = "Illbient"
            java.lang.String r168 = "Industro-Goth"
            java.lang.String r169 = "Jam Band"
            java.lang.String r170 = "Krautrock"
            java.lang.String r171 = "Leftfield"
            java.lang.String r172 = "Lounge"
            java.lang.String r173 = "Math Rock"
            java.lang.String r174 = "New Romantic"
            java.lang.String r175 = "Nu-Breakz"
            java.lang.String r176 = "Post-Punk"
            java.lang.String r177 = "Post-Rock"
            java.lang.String r178 = "Psytrance"
            java.lang.String r179 = "Shoegaze"
            java.lang.String r180 = "Space Rock"
            java.lang.String r181 = "Trop Rock"
            java.lang.String r182 = "World Music"
            java.lang.String r183 = "Neoclassical"
            java.lang.String r184 = "Audiobook"
            java.lang.String r185 = "Audio theatre"
            java.lang.String r186 = "Neue Deutsche Welle"
            java.lang.String r187 = "Podcast"
            java.lang.String r188 = "Indie-Rock"
            java.lang.String r189 = "G-Funk"
            java.lang.String r190 = "Dubstep"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192}
            com.google.android.exoplayer2.extractor.mp4.MetadataUtil.STANDARD_GENRES = r0
            return
    }

    private MetadataUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.exoplayer2.Format getFormatWithMetadata(int r3, com.google.android.exoplayer2.Format r4, com.google.android.exoplayer2.metadata.Metadata r5, com.google.android.exoplayer2.metadata.Metadata r6, com.google.android.exoplayer2.extractor.GaplessInfoHolder r7) {
            r0 = 0
            r1 = 1
            if (r3 != r1) goto L1a
            boolean r3 = r7.hasGaplessInfo()
            if (r3 == 0) goto L12
            int r3 = r7.encoderDelay
            int r6 = r7.encoderPadding
            com.google.android.exoplayer2.Format r4 = r4.copyWithGaplessInfo(r3, r6)
        L12:
            if (r5 == 0) goto L19
            com.google.android.exoplayer2.Format r3 = r4.copyWithMetadata(r5)
            return r3
        L19:
            return r4
        L1a:
            r5 = 2
            if (r3 != r5) goto L69
            if (r6 == 0) goto L69
            r3 = r0
        L20:
            int r5 = r6.length()
            if (r3 >= r5) goto L69
            com.google.android.exoplayer2.metadata.Metadata$Entry r5 = r6.get(r3)
            boolean r7 = r5 instanceof com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry
            if (r7 == 0) goto L67
            com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry r5 = (com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry) r5
            java.lang.String r7 = r5.key
            java.lang.String r2 = "com.android.capture.fps"
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L67
            int r7 = r5.typeIndicator
            r2 = 23
            if (r7 != r2) goto L67
            byte[] r7 = r5.value     // Catch: java.lang.NumberFormatException -> L60
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.wrap(r7)     // Catch: java.lang.NumberFormatException -> L60
            java.nio.FloatBuffer r7 = r7.asFloatBuffer()     // Catch: java.lang.NumberFormatException -> L60
            float r7 = r7.get()     // Catch: java.lang.NumberFormatException -> L60
            com.google.android.exoplayer2.Format r4 = r4.copyWithFrameRate(r7)     // Catch: java.lang.NumberFormatException -> L60
            com.google.android.exoplayer2.metadata.Metadata r7 = new com.google.android.exoplayer2.metadata.Metadata     // Catch: java.lang.NumberFormatException -> L60
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]     // Catch: java.lang.NumberFormatException -> L60
            r2[r0] = r5     // Catch: java.lang.NumberFormatException -> L60
            r7.<init>(r2)     // Catch: java.lang.NumberFormatException -> L60
            com.google.android.exoplayer2.Format r4 = r4.copyWithMetadata(r7)     // Catch: java.lang.NumberFormatException -> L60
            goto L67
        L60:
            java.lang.String r5 = "MetadataUtil"
            java.lang.String r7 = "Ignoring invalid framerate"
            com.google.android.exoplayer2.util.Log.w(r5, r7)
        L67:
            int r3 = r3 + r1
            goto L20
        L69:
            return r4
    }

    private static com.google.android.exoplayer2.metadata.id3.CommentFrame parseCommentAttribute(int r3, com.google.android.exoplayer2.util.ParsableByteArray r4) {
            int r0 = r4.readInt()
            int r1 = r4.readInt()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            if (r1 != r2) goto L20
            r3 = 8
            r4.skipBytes(r3)
            int r0 = r0 + (-16)
            java.lang.String r3 = r4.readNullTerminatedString(r0)
            com.google.android.exoplayer2.metadata.id3.CommentFrame r4 = new com.google.android.exoplayer2.metadata.id3.CommentFrame
            java.lang.String r0 = "und"
            r4.<init>(r0, r3, r3)
            return r4
        L20:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to parse comment attribute: "
            r4.<init>(r0)
            java.lang.String r3 = com.google.android.exoplayer2.extractor.mp4.Atom.getAtomTypeString(r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "MetadataUtil"
            com.google.android.exoplayer2.util.Log.w(r4, r3)
            r3 = 0
            return r3
    }

    private static com.google.android.exoplayer2.metadata.id3.ApicFrame parseCoverArt(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            int r0 = r5.readInt()
            int r1 = r5.readInt()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            java.lang.String r3 = "MetadataUtil"
            r4 = 0
            if (r1 != r2) goto L42
            int r1 = r5.readInt()
            int r1 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomFlags(r1)
            r2 = 13
            if (r1 != r2) goto L1f
            java.lang.String r2 = "image/jpeg"
            goto L27
        L1f:
            r2 = 14
            if (r1 != r2) goto L26
            java.lang.String r2 = "image/png"
            goto L27
        L26:
            r2 = r4
        L27:
            if (r2 != 0) goto L2f
            java.lang.String r5 = "Unrecognized cover art flags: "
            J3.C1344j.g(r1, r5, r3)
            return r4
        L2f:
            r1 = 4
            r5.skipBytes(r1)
            int r0 = r0 + (-16)
            byte[] r1 = new byte[r0]
            r3 = 0
            r5.readBytes(r1, r3, r0)
            com.google.android.exoplayer2.metadata.id3.ApicFrame r5 = new com.google.android.exoplayer2.metadata.id3.ApicFrame
            r0 = 3
            r5.<init>(r2, r4, r0, r1)
            return r5
        L42:
            java.lang.String r5 = "Failed to parse cover art attribute"
            com.google.android.exoplayer2.util.Log.w(r3, r5)
            return r4
    }

    public static com.google.android.exoplayer2.metadata.Metadata.Entry parseIlstElement(com.google.android.exoplayer2.util.ParsableByteArray r6) {
            java.lang.String r0 = "Skipped unknown metadata entry: "
            int r1 = r6.getPosition()
            int r2 = r6.readInt()
            int r2 = r2 + r1
            int r1 = r6.readInt()
            int r3 = r1 >> 24
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 169(0xa9, float:2.37E-43)
            if (r3 == r4) goto L11b
            r4 = 253(0xfd, float:3.55E-43)
            if (r3 != r4) goto L1d
            goto L11b
        L1d:
            r3 = 1735291493(0x676e7265, float:1.1260334E24)
            if (r1 != r3) goto L2d
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseStandardGenreAttribute(r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L2a:
            r0 = move-exception
            goto L1db
        L2d:
            r3 = 1684632427(0x6469736b, float:1.7225632E22)
            if (r1 != r3) goto L3c
            java.lang.String r0 = "TPOS"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseIndexAndCountAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L3c:
            r3 = 1953655662(0x74726b6e, float:7.6825853E31)
            if (r1 != r3) goto L4b
            java.lang.String r0 = "TRCK"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseIndexAndCountAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L4b:
            r3 = 1953329263(0x746d706f, float:7.5247484E31)
            r4 = 0
            r5 = 1
            if (r1 != r3) goto L5c
            java.lang.String r0 = "TBPM"
            com.google.android.exoplayer2.metadata.id3.Id3Frame r0 = parseUint8Attribute(r1, r0, r6, r5, r4)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L5c:
            r3 = 1668311404(0x6370696c, float:4.434815E21)
            if (r1 != r3) goto L6b
            java.lang.String r0 = "TCMP"
            com.google.android.exoplayer2.metadata.id3.Id3Frame r0 = parseUint8Attribute(r1, r0, r6, r5, r5)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L6b:
            r3 = 1668249202(0x636f7672, float:4.4173067E21)
            if (r1 != r3) goto L78
            com.google.android.exoplayer2.metadata.id3.ApicFrame r0 = parseCoverArt(r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L78:
            r3 = 1631670868(0x61415254, float:2.2288462E20)
            if (r1 != r3) goto L87
            java.lang.String r0 = "TPE2"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L87:
            r3 = 1936682605(0x736f6e6d, float:1.8969706E31)
            if (r1 != r3) goto L96
            java.lang.String r0 = "TSOT"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L96:
            r3 = 1936679276(0x736f616c, float:1.8965681E31)
            if (r1 != r3) goto La5
            java.lang.String r0 = "TSO2"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        La5:
            r3 = 1936679282(0x736f6172, float:1.8965689E31)
            if (r1 != r3) goto Lb4
            java.lang.String r0 = "TSOA"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        Lb4:
            r3 = 1936679265(0x736f6161, float:1.8965668E31)
            if (r1 != r3) goto Lc3
            java.lang.String r0 = "TSOP"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        Lc3:
            r3 = 1936679791(0x736f636f, float:1.8966304E31)
            if (r1 != r3) goto Ld2
            java.lang.String r0 = "TSOC"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        Ld2:
            r3 = 1920233063(0x72746e67, float:4.84146E30)
            if (r1 != r3) goto Le1
            java.lang.String r0 = "ITUNESADVISORY"
            com.google.android.exoplayer2.metadata.id3.Id3Frame r0 = parseUint8Attribute(r1, r0, r6, r4, r4)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        Le1:
            r3 = 1885823344(0x70676170, float:2.8643533E29)
            if (r1 != r3) goto Lf0
            java.lang.String r0 = "ITUNESGAPLESS"
            com.google.android.exoplayer2.metadata.id3.Id3Frame r0 = parseUint8Attribute(r1, r0, r6, r4, r5)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        Lf0:
            r3 = 1936683886(0x736f736e, float:1.8971255E31)
            if (r1 != r3) goto Lff
            java.lang.String r0 = "TVSHOWSORT"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        Lff:
            r3 = 1953919848(0x74767368, float:7.810338E31)
            if (r1 != r3) goto L10e
            java.lang.String r0 = "TVSHOW"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L10e:
            r3 = 757935405(0x2d2d2d2d, float:9.8439425E-12)
            if (r1 != r3) goto L1ad
            com.google.android.exoplayer2.metadata.id3.Id3Frame r0 = parseInternalAttribute(r6, r2)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L11b:
            r3 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r1
            r4 = 6516084(0x636d74, float:9.130979E-39)
            if (r3 != r4) goto L12c
            com.google.android.exoplayer2.metadata.id3.CommentFrame r0 = parseCommentAttribute(r1, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L12c:
            r4 = 7233901(0x6e616d, float:1.0136854E-38)
            if (r3 == r4) goto L1d1
            r4 = 7631467(0x74726b, float:1.0693963E-38)
            if (r3 != r4) goto L138
            goto L1d1
        L138:
            r4 = 6516589(0x636f6d, float:9.131686E-39)
            if (r3 == r4) goto L1c7
            r4 = 7828084(0x777274, float:1.0969482E-38)
            if (r3 != r4) goto L144
            goto L1c7
        L144:
            r4 = 6578553(0x646179, float:9.218516E-39)
            if (r3 != r4) goto L153
            java.lang.String r0 = "TDRC"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L153:
            r4 = 4280916(0x415254, float:5.998841E-39)
            if (r3 != r4) goto L162
            java.lang.String r0 = "TPE1"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L162:
            r4 = 7630703(0x746f6f, float:1.0692892E-38)
            if (r3 != r4) goto L171
            java.lang.String r0 = "TSSE"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L171:
            r4 = 6384738(0x616c62, float:8.946924E-39)
            if (r3 != r4) goto L180
            java.lang.String r0 = "TALB"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L180:
            r4 = 7108978(0x6c7972, float:9.9618E-39)
            if (r3 != r4) goto L18f
            java.lang.String r0 = "USLT"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L18f:
            r4 = 6776174(0x67656e, float:9.495442E-39)
            if (r3 != r4) goto L19e
            java.lang.String r0 = "TCON"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L19e:
            r4 = 6779504(0x677270, float:9.500109E-39)
            if (r3 != r4) goto L1ad
            java.lang.String r0 = "TIT1"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L1ad:
            java.lang.String r3 = "MetadataUtil"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2a
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = com.google.android.exoplayer2.extractor.mp4.Atom.getAtomTypeString(r1)     // Catch: java.lang.Throwable -> L2a
            r4.append(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.util.Log.d(r3, r0)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            r6 = 0
            return r6
        L1c7:
            java.lang.String r0 = "TCOM"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L1d1:
            java.lang.String r0 = "TIT2"
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = parseTextAttribute(r1, r0, r6)     // Catch: java.lang.Throwable -> L2a
            r6.setPosition(r2)
            return r0
        L1db:
            r6.setPosition(r2)
            throw r0
    }

    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame parseIndexAndCountAttribute(int r4, java.lang.String r5, com.google.android.exoplayer2.util.ParsableByteArray r6) {
            int r0 = r6.readInt()
            int r1 = r6.readInt()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            r3 = 0
            if (r1 != r2) goto L43
            r1 = 22
            if (r0 < r1) goto L43
            r0 = 10
            r6.skipBytes(r0)
            int r0 = r6.readUnsignedShort()
            if (r0 <= 0) goto L43
            java.lang.String r4 = ""
            java.lang.String r4 = F9.c.a(r0, r4)
            int r6 = r6.readUnsignedShort()
            if (r6 <= 0) goto L3d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = "/"
            r0.append(r4)
            r0.append(r6)
            java.lang.String r4 = r0.toString()
        L3d:
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r6 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            r6.<init>(r5, r3, r4)
            return r6
        L43:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to parse index/count attribute: "
            r5.<init>(r6)
            java.lang.String r4 = com.google.android.exoplayer2.extractor.mp4.Atom.getAtomTypeString(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "MetadataUtil"
            com.google.android.exoplayer2.util.Log.w(r5, r4)
            return r3
    }

    private static com.google.android.exoplayer2.metadata.id3.Id3Frame parseInternalAttribute(com.google.android.exoplayer2.util.ParsableByteArray r10, int r11) {
            r0 = 0
            r1 = -1
            r2 = r0
            r3 = r2
            r4 = r1
            r5 = r4
        L6:
            int r6 = r10.getPosition()
            if (r6 >= r11) goto L41
            int r6 = r10.getPosition()
            int r7 = r10.readInt()
            int r8 = r10.readInt()
            r9 = 4
            r10.skipBytes(r9)
            r9 = 1835360622(0x6d65616e, float:4.4368658E27)
            if (r8 != r9) goto L28
            int r7 = r7 + (-12)
            java.lang.String r2 = r10.readNullTerminatedString(r7)
            goto L6
        L28:
            r9 = 1851878757(0x6e616d65, float:1.7441594E28)
            if (r8 != r9) goto L34
            int r7 = r7 + (-12)
            java.lang.String r3 = r10.readNullTerminatedString(r7)
            goto L6
        L34:
            r9 = 1684108385(0x64617461, float:1.6635614E22)
            if (r8 != r9) goto L3b
            r4 = r6
            r5 = r7
        L3b:
            int r7 = r7 + (-12)
            r10.skipBytes(r7)
            goto L6
        L41:
            if (r2 == 0) goto L5b
            if (r3 == 0) goto L5b
            if (r4 != r1) goto L48
            goto L5b
        L48:
            r10.setPosition(r4)
            r11 = 16
            r10.skipBytes(r11)
            int r5 = r5 - r11
            java.lang.String r10 = r10.readNullTerminatedString(r5)
            com.google.android.exoplayer2.metadata.id3.InternalFrame r11 = new com.google.android.exoplayer2.metadata.id3.InternalFrame
            r11.<init>(r2, r3, r10)
            return r11
        L5b:
            return r0
    }

    public static com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry parseMdtaMetadataEntryFromIlst(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5, java.lang.String r6) {
        L0:
            int r0 = r4.getPosition()
            if (r0 >= r5) goto L2e
            int r1 = r4.readInt()
            int r2 = r4.readInt()
            r3 = 1684108385(0x64617461, float:1.6635614E22)
            if (r2 != r3) goto L29
            int r5 = r4.readInt()
            int r0 = r4.readInt()
            int r1 = r1 + (-16)
            byte[] r2 = new byte[r1]
            r3 = 0
            r4.readBytes(r2, r3, r1)
            com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry r4 = new com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry
            r4.<init>(r6, r2, r0, r5)
            return r4
        L29:
            int r0 = r0 + r1
            r4.setPosition(r0)
            goto L0
        L2e:
            r4 = 0
            return r4
    }

    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame parseStandardGenreAttribute(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            int r3 = parseUint8AttributeValue(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.STANDARD_GENRES
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            com.google.android.exoplayer2.util.Log.w(r3, r1)
            return r0
    }

    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame parseTextAttribute(int r4, java.lang.String r5, com.google.android.exoplayer2.util.ParsableByteArray r6) {
            int r0 = r6.readInt()
            int r1 = r6.readInt()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            r3 = 0
            if (r1 != r2) goto L1f
            r4 = 8
            r6.skipBytes(r4)
            int r0 = r0 + (-16)
            java.lang.String r4 = r6.readNullTerminatedString(r0)
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r6 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            r6.<init>(r5, r3, r4)
            return r6
        L1f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to parse text attribute: "
            r5.<init>(r6)
            java.lang.String r4 = com.google.android.exoplayer2.extractor.mp4.Atom.getAtomTypeString(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "MetadataUtil"
            com.google.android.exoplayer2.util.Log.w(r5, r4)
            return r3
    }

    private static com.google.android.exoplayer2.metadata.id3.Id3Frame parseUint8Attribute(int r0, java.lang.String r1, com.google.android.exoplayer2.util.ParsableByteArray r2, boolean r3, boolean r4) {
            int r2 = parseUint8AttributeValue(r2)
            if (r4 == 0) goto Lb
            r4 = 1
            int r2 = java.lang.Math.min(r4, r2)
        Lb:
            r4 = 0
            if (r2 < 0) goto L26
            if (r3 == 0) goto L1a
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r0.<init>(r1, r4, r2)
            return r0
        L1a:
            com.google.android.exoplayer2.metadata.id3.CommentFrame r0 = new com.google.android.exoplayer2.metadata.id3.CommentFrame
            java.lang.String r3 = "und"
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r0.<init>(r3, r1, r2)
            return r0
        L26:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to parse uint8 attribute: "
            r1.<init>(r2)
            java.lang.String r0 = com.google.android.exoplayer2.extractor.mp4.Atom.getAtomTypeString(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MetadataUtil"
            com.google.android.exoplayer2.util.Log.w(r1, r0)
            return r4
    }

    private static int parseUint8AttributeValue(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            r0 = 4
            r2.skipBytes(r0)
            int r0 = r2.readInt()
            r1 = 1684108385(0x64617461, float:1.6635614E22)
            if (r0 != r1) goto L17
            r0 = 8
            r2.skipBytes(r0)
            int r2 = r2.readUnsignedByte()
            return r2
        L17:
            java.lang.String r2 = "MetadataUtil"
            java.lang.String r0 = "Failed to parse uint8 attribute value"
            com.google.android.exoplayer2.util.Log.w(r2, r0)
            r2 = -1
            return r2
    }
}
