package p389Sb;

import com.apple.android.music.download.controller.C12357a;
import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: renamed from: Sb.g5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6057g5 {

    /* JADX INFO: renamed from: a */
    public final boolean f20438a;

    /* JADX INFO: renamed from: b */
    public final boolean f20439b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6057g5() {
        boolean z10 = false;
        this(63, z10, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6057g5)) {
            return false;
        }
        C6057g5 c6057g5 = (C6057g5) obj;
        c6057g5.getClass();
        return this.f20438a == c6057g5.f20438a && this.f20439b == c6057g5.f20439b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20439b) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(Boolean.hashCode(false) * 31, 31, false), 31, false), 31, false), 31, this.f20438a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackActionButtonMode(isEditMode=false, isAddToPlaylistMode=false, isItemSelected=false, isShowOffYourPlaylistMode=false, isActionDisabled=");
        sb2.append(this.f20438a);
        sb2.append(", isDownloaderStopped=");
        return C2501h.m3991b(sb2, this.f20439b, ")");
    }

    public C6057g5(boolean z10, boolean z11) {
        this.f20438a = z10;
        this.f20439b = z11;
    }

    public /* synthetic */ C6057g5(int i10, boolean z10, boolean z11) {
        this((i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? C12357a.m16317m() : z11);
    }
}
