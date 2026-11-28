package p969y6;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;

/* JADX INFO: renamed from: y6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25287a extends UpdateLibraryEvent {

    /* JADX INFO: renamed from: d */
    public int f86762d;

    /* JADX INFO: renamed from: e */
    public int f86763e;

    /* JADX INFO: renamed from: f */
    public int f86764f;

    /* JADX INFO: renamed from: g */
    public int f86765g;

    public final String toString() {
        return "UpdateLibraryDeorphaningEvent numOfDeletedFiles: " + this.f86763e + " numOfRepairedFiles: " + this.f86764f + " numOfNonOrphanFiles: " + this.f86765g + " numOfItemsWithNoAsset: " + this.f86762d;
    }
}
