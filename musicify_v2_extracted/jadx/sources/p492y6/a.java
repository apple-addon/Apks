package p492y6;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends UpdateLibraryEvent {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f84877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f84878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f84879g;

    public final String toString() {
        return "UpdateLibraryDeorphaningEvent numOfDeletedFiles: " + this.f84877e + " numOfRepairedFiles: " + this.f84878f + " numOfNonOrphanFiles: " + this.f84879g + " numOfItemsWithNoAsset: " + this.f84876d;
    }
}
