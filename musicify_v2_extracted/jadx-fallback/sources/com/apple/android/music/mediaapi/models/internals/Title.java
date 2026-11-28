package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title;", "Ljava/io/Serializable;", "stringForDisplay", "", "<init>", "(Ljava/lang/String;)V", "getStringForDisplay", "()Ljava/lang/String;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.mediaapi.models.internals.Title.Companion.TitleSerializer.class)
public final class Title implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.Title.Companion Companion = null;
    private final java.lang.String stringForDisplay;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Title;", "serializer", "()Lbk/c;", "TitleSerializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Title$Companion$TitleSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Title;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Title;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Title;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class TitleSerializer implements p044bk.c<com.apple.android.music.mediaapi.models.internals.Title> {
            public static final com.apple.android.music.mediaapi.models.internals.Title.Companion.TitleSerializer INSTANCE = null;
            private static final p088dk.e descriptor = null;

            static {
                    com.apple.android.music.mediaapi.models.internals.Title$Companion$TitleSerializer r0 = new com.apple.android.music.mediaapi.models.internals.Title$Companion$TitleSerializer
                    r0.<init>()
                    com.apple.android.music.mediaapi.models.internals.Title.Companion.TitleSerializer.INSTANCE = r0
                    r0 = 0
                    dk.e[] r0 = new p088dk.e[r0]
                    java.lang.String r1 = "Title"
                    dk.f r0 = p088dk.h.b(r1, r0)
                    com.apple.android.music.mediaapi.models.internals.Title.Companion.TitleSerializer.descriptor = r0
                    return
            }

            private TitleSerializer() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            @Override // p044bk.b
            public com.apple.android.music.mediaapi.models.internals.Title deserialize(ek.c r2) {
                    r1 = this;
                    java.lang.String r1 = "decoder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    boolean r1 = r2 instanceof gk.k
                    r0 = 0
                    if (r1 == 0) goto Ld
                    gk.k r2 = (gk.k) r2
                    goto Le
                Ld:
                    r2 = r0
                Le:
                    if (r2 == 0) goto L4c
                    gk.l r1 = r2.A()
                    boolean r2 = r1 instanceof gk.B
                    if (r2 == 0) goto L24
                    com.apple.android.music.mediaapi.models.internals.Title r2 = new com.apple.android.music.mediaapi.models.internals.Title
                    gk.B r1 = (gk.B) r1
                    java.lang.String r1 = r1.d()
                    r2.<init>(r1)
                    return r2
                L24:
                    boolean r2 = r1 instanceof gk.y
                    if (r2 == 0) goto L44
                    gk.y r1 = gk.m.k(r1)
                    java.lang.String r2 = "stringForDisplay"
                    java.lang.Object r1 = r1.get(r2)
                    gk.l r1 = (gk.l) r1
                    if (r1 == 0) goto L3e
                    gk.B r1 = gk.m.l(r1)
                    java.lang.String r0 = r1.d()
                L3e:
                    com.apple.android.music.mediaapi.models.internals.Title r1 = new com.apple.android.music.mediaapi.models.internals.Title
                    r1.<init>(r0)
                    return r1
                L44:
                    bk.i r1 = new bk.i
                    java.lang.String r2 = "Expected string or object"
                    r1.<init>(r2)
                    throw r1
                L4c:
                    bk.i r1 = new bk.i
                    java.lang.String r2 = "Expected JSON decoder"
                    r1.<init>(r2)
                    throw r1
            }

            @Override // p044bk.b
            public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
                    r0 = this;
                    com.apple.android.music.mediaapi.models.internals.Title r0 = r0.deserialize(r1)
                    return r0
            }

            @Override // p044bk.j, p044bk.b
            public p088dk.e getDescriptor() {
                    r0 = this;
                    dk.e r0 = com.apple.android.music.mediaapi.models.internals.Title.Companion.TitleSerializer.descriptor
                    return r0
            }

            public void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Title r2) {
                    r0 = this;
                    java.lang.String r0 = "encoder"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    boolean r0 = r1 instanceof gk.p
                    if (r0 == 0) goto L11
                    gk.p r1 = (gk.p) r1
                    goto L12
                L11:
                    r1 = 0
                L12:
                    if (r1 == 0) goto L1e
                    java.lang.String r0 = r2.getStringForDisplay()
                    if (r0 == 0) goto L1d
                    r1.D0(r0)
                L1d:
                    return
                L1e:
                    bk.i r0 = new bk.i
                    java.lang.String r1 = "Expected JSON encoder"
                    r0.<init>(r1)
                    throw r0
            }

            @Override // p044bk.j
            public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.models.internals.Title r2 = (com.apple.android.music.mediaapi.models.internals.Title) r2
                    r0.serialize(r1, r2)
                    return
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Title> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Title$Companion$TitleSerializer r0 = com.apple.android.music.mediaapi.models.internals.Title.Companion.TitleSerializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Title$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Title$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Title.Companion = r0
            return
    }

    public Title(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.stringForDisplay = r1
            return
    }

    public final java.lang.String getStringForDisplay() {
            r0 = this;
            java.lang.String r0 = r0.stringForDisplay
            return r0
    }
}
