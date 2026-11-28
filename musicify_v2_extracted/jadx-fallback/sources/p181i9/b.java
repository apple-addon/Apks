package p181i9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59738e;

    public b() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f59736c = r0
            r0 = 0
            r1.f59738e = r0
            return
    }

    @Override // com.apple.android.music.common.C3568x
    public final int a(com.apple.android.music.model.CollectionItemView r4) {
            r3 = this;
            if (r4 == 0) goto L2e
            int r0 = r4.getContentType()
            r1 = 17
            if (r0 != r1) goto L25
            java.lang.String r0 = r4.getTitle()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r2 = 2132018911(0x7f1406df, float:1.9676142E38)
            java.lang.String r1 = r1.getString(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L25
            r3 = 2131559400(0x7f0d03e8, float:1.8744143E38)
            return r3
        L25:
            int r4 = r4.getContentType()
            int r3 = r3.b(r4)
            return r3
        L2e:
            int r3 = r3.f42692a
            return r3
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r3) {
            r2 = this;
            if (r3 == 0) goto L76
            r0 = 1
            if (r3 == r0) goto L72
            r0 = 2
            if (r3 == r0) goto L6e
            r0 = 3
            if (r3 == r0) goto L72
            r0 = 4
            if (r3 == r0) goto L62
            r0 = 6
            if (r3 == r0) goto L5e
            r0 = 7
            if (r3 == r0) goto L5a
            r0 = 8
            if (r3 == r0) goto L56
            r0 = 17
            r1 = -1
            if (r3 == r0) goto L4d
            r0 = 30
            if (r3 == r0) goto L49
            r0 = 36
            if (r3 == r0) goto L72
            r0 = 39
            if (r3 == r0) goto L44
            r0 = 43
            if (r3 == r0) goto L6a
            r0 = 47
            if (r3 == r0) goto L40
            r0 = 26
            if (r3 == r0) goto L72
            r0 = 27
            if (r3 == r0) goto L3c
            int r2 = r2.f42692a
            return r2
        L3c:
            r2 = 2131559487(0x7f0d043f, float:1.874432E38)
            return r2
        L40:
            r2 = 2131559419(0x7f0d03fb, float:1.8744182E38)
            return r2
        L44:
            int r2 = r2.f59737d
            if (r2 == r1) goto L52
            return r2
        L49:
            r2 = 2131559399(0x7f0d03e7, float:1.874414E38)
            return r2
        L4d:
            int r2 = r2.f59736c
            if (r2 == r1) goto L52
            return r2
        L52:
            r2 = 2131559358(0x7f0d03be, float:1.8744058E38)
            return r2
        L56:
            r2 = 2131559388(0x7f0d03dc, float:1.8744119E38)
            return r2
        L5a:
            r2 = 2131560265(0x7f0d0749, float:1.8745897E38)
            return r2
        L5e:
            r2 = 2131559391(0x7f0d03df, float:1.8744125E38)
            return r2
        L62:
            boolean r2 = r2.f59738e
            if (r2 == 0) goto L6a
            r2 = 2131559390(0x7f0d03de, float:1.8744123E38)
            return r2
        L6a:
            r2 = 2131559400(0x7f0d03e8, float:1.8744143E38)
            return r2
        L6e:
            r2 = 2131559488(0x7f0d0440, float:1.8744321E38)
            return r2
        L72:
            r2 = 2131560253(0x7f0d073d, float:1.8745873E38)
            return r2
        L76:
            r2 = 2131559412(0x7f0d03f4, float:1.8744167E38)
            return r2
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            if (r2 == 0) goto L7
            int r0 = r2.getContentType()
            return r0
        L7:
            r0 = 0
            return r0
    }
}
