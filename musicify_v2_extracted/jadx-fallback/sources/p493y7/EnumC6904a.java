package p493y7;

/* JADX INFO: renamed from: y7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC6904a extends java.lang.Enum<p493y7.EnumC6904a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p493y7.EnumC6904a[] $VALUES = null;
    public static final p493y7.EnumC6904a AlbumMultiArtist = null;
    public static final p493y7.EnumC6904a AlbumOneArtist = null;
    public static final p493y7.EnumC6904a MixedPlaylist = null;
    public static final p493y7.EnumC6904a Playlist = null;
    private final float minHeight;

    static {
            y7.a r0 = new y7.a
            float r1 = p493y7.C6905b.c.f84947a
            java.lang.String r2 = "AlbumOneArtist"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p493y7.EnumC6904a.AlbumOneArtist = r0
            y7.a r1 = new y7.a
            float r2 = p493y7.C6905b.C0892b.f84946a
            java.lang.String r3 = "AlbumMultiArtist"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p493y7.EnumC6904a.AlbumMultiArtist = r1
            y7.a r2 = new y7.a
            float r3 = p493y7.C6905b.d.f84948a
            java.lang.String r4 = "Playlist"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p493y7.EnumC6904a.Playlist = r2
            y7.a r3 = new y7.a
            float r4 = p493y7.C6905b.a.f84945a
            java.lang.String r5 = "MixedPlaylist"
            r6 = 3
            r3.<init>(r5, r6, r4)
            p493y7.EnumC6904a.MixedPlaylist = r3
            y7.a[] r0 = new p493y7.EnumC6904a[]{r0, r1, r2, r3}
            p493y7.EnumC6904a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p493y7.EnumC6904a.$ENTRIES = r0
            return
    }

    public EnumC6904a(java.lang.String r1, int r2, float r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.minHeight = r3
            return
    }

    public static p493y7.EnumC6904a valueOf(java.lang.String r1) {
            java.lang.Class<y7.a> r0 = p493y7.EnumC6904a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            y7.a r1 = (p493y7.EnumC6904a) r1
            return r1
    }

    public static p493y7.EnumC6904a[] values() {
            y7.a[] r0 = p493y7.EnumC6904a.$VALUES
            java.lang.Object r0 = r0.clone()
            y7.a[] r0 = (p493y7.EnumC6904a[]) r0
            return r0
    }

    public final float a() {
            r0 = this;
            float r0 = r0.minHeight
            return r0
    }
}
