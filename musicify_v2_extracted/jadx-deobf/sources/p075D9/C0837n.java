package p075D9;

import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;
import p118F9.C1369o;
import p259M6.C3651d;
import p870s8.C23128j;

/* JADX INFO: renamed from: D9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0837n implements C23128j.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RemoveOfflineAvailableMLAction f2823a;

    public C0837n(RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction) {
        this.f2823a = removeOfflineAvailableMLAction;
    }

    @Override // p870s8.C23128j.b
    /* JADX INFO: renamed from: a */
    public final void mo1489a() {
        int i10 = 0;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = this.f2823a;
        String str = removeOfflineAvailableMLAction.f46648h;
        int i11 = removeOfflineAvailableMLAction.f46650j;
        boolean z10 = removeOfflineAvailableMLAction.f46649i;
        C3651d c3651dM2314k = C1369o.m2314k(str, i11, z10, null);
        try {
            if (!removeOfflineAvailableMLAction.f2807a) {
                removeOfflineAvailableMLAction.m16892p(c3651dM2314k, false);
            } else if (C1369o.m2324u(i11)) {
                C1369o.m2307d(i11, str, z10).m32295j(new C0833j(removeOfflineAvailableMLAction, c3651dM2314k), new C0834k(removeOfflineAvailableMLAction, i10));
            }
        } catch (NumberFormatException e10) {
            removeOfflineAvailableMLAction.mo1477a();
            StringBuilder sb2 = new StringBuilder("RemoveOfflineAvailableMLAction2 There was an exception while trying to clear the item downloaded state  of an entity with type ");
            BaseContentItem baseContentItem = removeOfflineAvailableMLAction.f46647g;
            sb2.append(baseContentItem.getContentType());
            sb2.append(" and exception is ");
            sb2.append(e10.getMessage());
            removeOfflineAvailableMLAction.m16893q(baseContentItem, sb2.toString());
        }
    }

    @Override // p870s8.C23128j.b
    /* JADX INFO: renamed from: b */
    public final void mo1490b() {
        this.f2823a.mo1477a();
    }
}
