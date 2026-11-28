package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u001a\u0010\u0010\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\fJ-\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils;", "", "<init>", "()V", "", "jsonString", "", "Lcom/apple/android/music/library/model/LibrarySections;", "deserializeLibrarySections", "(Ljava/lang/String;)Ljava/util/List;", "sections", "serializeLibrarySections", "(Ljava/util/List;)Ljava/lang/String;", "Landroid/util/Pair;", "", "", "positions", "serializeSectionPositions", "deserializeSectionPositions", "TAG", "Ljava/lang/String;", "Lgk/c;", "json", "Lgk/c;", "LibrarySectionsSerializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibrarySectionsSerializationUtils {
    public static final int $stable = 0;
    public static final com.apple.android.music.library.model.LibrarySectionsSerializationUtils INSTANCE = null;
    private static final java.lang.String TAG = null;
    private static final gk.AbstractC5005c json = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/library/model/LibrarySectionsSerializationUtils$LibrarySectionsSerializer;", "Lbk/c;", "Lcom/apple/android/music/library/model/LibrarySections;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/library/model/LibrarySections;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/library/model/LibrarySections;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LibrarySectionsSerializer implements p044bk.c<com.apple.android.music.library.model.LibrarySections> {
        public static final int $stable = 0;
        public static final com.apple.android.music.library.model.LibrarySectionsSerializationUtils.LibrarySectionsSerializer INSTANCE = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.library.model.LibrarySectionsSerializationUtils$LibrarySectionsSerializer r0 = new com.apple.android.music.library.model.LibrarySectionsSerializationUtils$LibrarySectionsSerializer
                r0.<init>()
                com.apple.android.music.library.model.LibrarySectionsSerializationUtils.LibrarySectionsSerializer.INSTANCE = r0
                java.lang.String r0 = "LibrarySections"
                dk.d$i r1 = dk.d.i.f56960a
                fk.g0 r0 = p088dk.h.a(r0, r1)
                com.apple.android.music.library.model.LibrarySectionsSerializationUtils.LibrarySectionsSerializer.descriptor = r0
                r0 = 8
                com.apple.android.music.library.model.LibrarySectionsSerializationUtils.LibrarySectionsSerializer.$stable = r0
                return
        }

        private LibrarySectionsSerializer() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p044bk.b
        public com.apple.android.music.library.model.LibrarySections deserialize(ek.c r1) {
                r0 = this;
                java.lang.String r0 = "decoder"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = r1.p0()
                com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.valueOf(r0)
                return r0
        }

        @Override // p044bk.b
        public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
                r0 = this;
                com.apple.android.music.library.model.LibrarySections r0 = r0.deserialize(r1)
                return r0
        }

        @Override // p044bk.j, p044bk.b
        public p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.LibrarySectionsSerializer.descriptor
                return r0
        }

        public void serialize(ek.d r1, com.apple.android.music.library.model.LibrarySections r2) {
                r0 = this;
                java.lang.String r0 = "encoder"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = r2.name()
                r1.D0(r0)
                return
        }

        @Override // p044bk.j
        public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
                r0.serialize(r1, r2)
                return
        }
    }

    static {
            com.apple.android.music.library.model.LibrarySectionsSerializationUtils r0 = new com.apple.android.music.library.model.LibrarySectionsSerializationUtils
            r0.<init>()
            com.apple.android.music.library.model.LibrarySectionsSerializationUtils.INSTANCE = r0
            java.lang.String r0 = "LibrarySectionsSerializationUtils"
            com.apple.android.music.library.model.LibrarySectionsSerializationUtils.TAG = r0
            Ck.o r0 = new Ck.o
            r1 = 4
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.library.model.LibrarySectionsSerializationUtils.json = r0
            r0 = 8
            com.apple.android.music.library.model.LibrarySectionsSerializationUtils.$stable = r0
            return
    }

    private LibrarySectionsSerializationUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    public static final java.util.List<com.apple.android.music.library.model.LibrarySections> deserializeLibrarySections(java.lang.String r5) {
            if (r5 == 0) goto L25
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L25
        L9:
            gk.c r0 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.json     // Catch: java.lang.Exception -> L25
            r0.getClass()     // Catch: java.lang.Exception -> L25
            fk.e r1 = new fk.e     // Catch: java.lang.Exception -> L25
            fk.y r2 = new fk.y     // Catch: java.lang.Exception -> L25
            java.lang.String r3 = "com.apple.android.music.library.model.LibrarySections"
            com.apple.android.music.library.model.LibrarySections[] r4 = com.apple.android.music.library.model.LibrarySections.values()     // Catch: java.lang.Exception -> L25
            r2.<init>(r3, r4)     // Catch: java.lang.Exception -> L25
            r1.<init>(r2)     // Catch: java.lang.Exception -> L25
            java.lang.Object r5 = r0.b(r1, r5)     // Catch: java.lang.Exception -> L25
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L25
            return r5
        L25:
            r5 = 0
            return r5
    }

    public static final java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> deserializeSectionPositions(java.lang.String r4) {
            if (r4 == 0) goto L5a
            int r0 = r4.length()
            if (r0 != 0) goto L9
            goto L5a
        L9:
            gk.c r0 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.json     // Catch: java.lang.Exception -> L56
            r0.getClass()     // Catch: java.lang.Exception -> L56
            fk.e r1 = new fk.e     // Catch: java.lang.Exception -> L56
            com.apple.android.music.library.model.SectionPosition$Companion r2 = com.apple.android.music.library.model.SectionPosition.Companion     // Catch: java.lang.Exception -> L56
            bk.c r2 = r2.serializer()     // Catch: java.lang.Exception -> L56
            r1.<init>(r2)     // Catch: java.lang.Exception -> L56
            java.lang.Object r4 = r0.b(r1, r4)     // Catch: java.lang.Exception -> L56
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L56
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Exception -> L56
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> L56
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)     // Catch: java.lang.Exception -> L56
            r0.<init>(r1)     // Catch: java.lang.Exception -> L56
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L56
        L30:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Exception -> L56
            if (r1 == 0) goto L55
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> L56
            com.apple.android.music.library.model.SectionPosition r1 = (com.apple.android.music.library.model.SectionPosition) r1     // Catch: java.lang.Exception -> L56
            android.util.Pair r2 = new android.util.Pair     // Catch: java.lang.Exception -> L56
            int r3 = r1.getPosition()     // Catch: java.lang.Exception -> L56
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L56
            boolean r1 = r1.getEnabled()     // Catch: java.lang.Exception -> L56
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Exception -> L56
            r2.<init>(r3, r1)     // Catch: java.lang.Exception -> L56
            r0.add(r2)     // Catch: java.lang.Exception -> L56
            goto L30
        L55:
            return r0
        L56:
            r4 = move-exception
            r4.toString()
        L5a:
            r4 = 0
            return r4
    }

    private static final kotlin.Unit json$lambda$0(gk.g r2) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r2.f58912c = r0
            r2.f58913d = r0
            r1 = 0
            r2.f58914e = r1
            r2.f58916g = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static final java.lang.String serializeLibrarySections(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r5) {
            if (r5 != 0) goto L3
            goto L24
        L3:
            gk.c r0 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            fk.e r1 = new fk.e     // Catch: java.lang.Exception -> L1d
            fk.y r2 = new fk.y     // Catch: java.lang.Exception -> L1d
            java.lang.String r3 = "com.apple.android.music.library.model.LibrarySections"
            com.apple.android.music.library.model.LibrarySections[] r4 = com.apple.android.music.library.model.LibrarySections.values()     // Catch: java.lang.Exception -> L1d
            r2.<init>(r3, r4)     // Catch: java.lang.Exception -> L1d
            r1.<init>(r2)     // Catch: java.lang.Exception -> L1d
            java.lang.String r5 = r0.d(r1, r5)     // Catch: java.lang.Exception -> L1d
            return r5
        L1d:
            r0 = move-exception
            r5.size()
            r0.toString()
        L24:
            r5 = 0
            return r5
    }

    public static final java.lang.String serializeSectionPositions(java.util.List<? extends android.util.Pair<java.lang.Integer, java.lang.Boolean>> r6) {
            if (r6 != 0) goto L3
            goto L61
        L3:
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> L44
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L44
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)     // Catch: java.lang.Exception -> L44
            r1.<init>(r2)     // Catch: java.lang.Exception -> L44
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L44
        L15:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L46
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Exception -> L44
            android.util.Pair r2 = (android.util.Pair) r2     // Catch: java.lang.Exception -> L44
            com.apple.android.music.library.model.SectionPosition r3 = new com.apple.android.music.library.model.SectionPosition     // Catch: java.lang.Exception -> L44
            java.lang.Object r4 = r2.first     // Catch: java.lang.Exception -> L44
            java.lang.String r5 = "first"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> L44
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Exception -> L44
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L44
            java.lang.Object r2 = r2.second     // Catch: java.lang.Exception -> L44
            java.lang.String r5 = "second"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L44
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L44
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L44
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> L44
            r1.add(r3)     // Catch: java.lang.Exception -> L44
            goto L15
        L44:
            r0 = move-exception
            goto L5b
        L46:
            gk.c r0 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.json     // Catch: java.lang.Exception -> L44
            r0.getClass()     // Catch: java.lang.Exception -> L44
            fk.e r2 = new fk.e     // Catch: java.lang.Exception -> L44
            com.apple.android.music.library.model.SectionPosition$Companion r3 = com.apple.android.music.library.model.SectionPosition.Companion     // Catch: java.lang.Exception -> L44
            bk.c r3 = r3.serializer()     // Catch: java.lang.Exception -> L44
            r2.<init>(r3)     // Catch: java.lang.Exception -> L44
            java.lang.String r6 = r0.d(r2, r1)     // Catch: java.lang.Exception -> L44
            return r6
        L5b:
            r6.size()
            r0.toString()
        L61:
            r6 = 0
            return r6
    }
}
