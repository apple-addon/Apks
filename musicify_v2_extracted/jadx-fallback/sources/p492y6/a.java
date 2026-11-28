package p492y6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f84877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f84878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f84879g;

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UpdateLibraryDeorphaningEvent numOfDeletedFiles: "
            r0.<init>(r1)
            int r1 = r2.f84877e
            r0.append(r1)
            java.lang.String r1 = " numOfRepairedFiles: "
            r0.append(r1)
            int r1 = r2.f84878f
            r0.append(r1)
            java.lang.String r1 = " numOfNonOrphanFiles: "
            r0.append(r1)
            int r1 = r2.f84879g
            r0.append(r1)
            java.lang.String r1 = " numOfItemsWithNoAsset: "
            r0.append(r1)
            int r2 = r2.f84876d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
