package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/LyricsAgent.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class LyricsAgent {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"LyricsAgent"})
    public static class LyricsAgentNative extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a> {
            private static final /* synthetic */ com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a[] $VALUES = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a Alias = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a Family = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a Full = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a Given = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a None = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a Other = null;

            static {
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r0 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a
                    java.lang.String r1 = "None"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.None = r0
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r1 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a
                    java.lang.String r2 = "Full"
                    r3 = 1
                    r1.<init>(r2, r3)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.Full = r1
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r2 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a
                    java.lang.String r3 = "Family"
                    r4 = 2
                    r2.<init>(r3, r4)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.Family = r2
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r3 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a
                    java.lang.String r4 = "Given"
                    r5 = 3
                    r3.<init>(r4, r5)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.Given = r3
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r4 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a
                    java.lang.String r5 = "Alias"
                    r6 = 4
                    r4.<init>(r5, r6)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.Alias = r4
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r5 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a
                    java.lang.String r6 = "Other"
                    r7 = 5
                    r5.<init>(r6, r7)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.Other = r5
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a[] r0 = new com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a[]{r0, r1, r2, r3, r4, r5}
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.$VALUES = r0
                    return
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a> r0 = com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a r1 = (com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a) r1
                    return r1
            }

            public static com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a[] values() {
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a[] r0 = com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a[] r0 = (com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a[]) r0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final enum b extends java.lang.Enum<com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b> {
            private static final /* synthetic */ com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b[] $VALUES = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b Character = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b Group = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b None = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b Organization = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b Other = null;
            public static final com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b Person = null;

            static {
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r0 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b
                    java.lang.String r1 = "None"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.None = r0
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r1 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b
                    java.lang.String r2 = "Person"
                    r3 = 1
                    r1.<init>(r2, r3)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.Person = r1
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r2 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b
                    java.lang.String r3 = "Character"
                    r4 = 2
                    r2.<init>(r3, r4)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.Character = r2
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r3 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b
                    java.lang.String r4 = "Group"
                    r5 = 3
                    r3.<init>(r4, r5)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.Group = r3
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r4 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b
                    java.lang.String r5 = "Organization"
                    r6 = 4
                    r4.<init>(r5, r6)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.Organization = r4
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r5 = new com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b
                    java.lang.String r6 = "Other"
                    r7 = 5
                    r5.<init>(r6, r7)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.Other = r5
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b[] r0 = new com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b[]{r0, r1, r2, r3, r4, r5}
                    com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.$VALUES = r0
                    return
            }

            public b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b> r0 = com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b r1 = (com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b) r1
                    return r1
            }

            public static com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b[] values() {
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b[] r0 = com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b[] r0 = (com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b[]) r0
                    return r0
            }
        }

        public LyricsAgentNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"getNameTypesAsInts"})
        @org.bytedeco.javacpp.annotation.StdVector
        private native int[] getNameTypes_();

        @org.bytedeco.javacpp.annotation.Name({"getName"})
        @org.bytedeco.javacpp.annotation.StdString
        private native java.lang.String getName_(@org.bytedeco.javacpp.annotation.Cast({"LyricsAgent::NameType"}) long r1);

        @org.bytedeco.javacpp.annotation.Name({"getType"})
        private native long getType_();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getId();

        public java.lang.String getName(com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a r3) {
                r2 = this;
                int r3 = r3.ordinal()
                long r0 = (long) r3
                java.lang.String r2 = r2.getName_(r0)
                return r2
        }

        public com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a[] getNameTypes() {
                r4 = this;
                int[] r4 = r4.getNameTypes_()
                int r0 = r4.length
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a[] r0 = new com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a[r0]
                r1 = 0
            L8:
                int r2 = r4.length
                if (r1 >= r2) goto L18
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$a[] r2 = com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.a.values()
                r3 = r4[r1]
                r2 = r2[r3]
                r0[r1] = r2
                int r1 = r1 + 1
                goto L8
            L18:
                return r0
        }

        public com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b getType() {
                r3 = this;
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentNative$b[] r0 = com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative.b.values()
                long r1 = r3.getType_()
                int r3 = (int) r1
                r3 = r0[r3]
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<LyricsAgent>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LyricsAgentPtr extends org.bytedeco.javacpp.Pointer {
        public LyricsAgentPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentPtr create() {
                com.apple.android.music.ttml.javanative.model.LyricsAgent$LyricsAgentPtr r0 = createSharedPtr()
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<LyricsAgent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentPtr createSharedPtr();

        public native com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentNative get();
    }

    public LyricsAgent() {
            r0 = this;
            r0.<init>()
            return
    }
}
