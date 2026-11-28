package D9;

import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements s8.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemoveOfflineAvailableMLAction f2821a;

    public n(RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction) {
        this.f2821a = removeOfflineAvailableMLAction;
    }

    @Override // s8.j.b
    public final void a() {
        int i10 = 0;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = this.f2821a;
        String str = removeOfflineAvailableMLAction.f45407h;
        int i11 = removeOfflineAvailableMLAction.f45409j;
        boolean z10 = removeOfflineAvailableMLAction.f45408i;
        M6.d dVarK = F9.o.k(str, i11, z10, null);
        try {
            if (!removeOfflineAvailableMLAction.f2805a) {
                removeOfflineAvailableMLAction.p(dVarK, false);
            } else if (F9.o.u(i11)) {
                F9.o.d(i11, str, z10).j(new j(removeOfflineAvailableMLAction, dVarK), new k(removeOfflineAvailableMLAction, i10));
            }
        } catch (NumberFormatException e10) {
            removeOfflineAvailableMLAction.a();
            StringBuilder sb2 = new StringBuilder("RemoveOfflineAvailableMLAction2 There was an exception while trying to clear the item downloaded state  of an entity with type ");
            BaseContentItem baseContentItem = removeOfflineAvailableMLAction.f45406g;
            sb2.append(baseContentItem.getContentType());
            sb2.append(" and exception is ");
            sb2.append(e10.getMessage());
            removeOfflineAvailableMLAction.q(baseContentItem, sb2.toString());
        }
    }

    @Override // s8.j.b
    public final void b() {
        this.f2821a.a();
    }
}
