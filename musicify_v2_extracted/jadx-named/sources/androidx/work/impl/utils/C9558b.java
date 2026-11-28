package androidx.work.impl.utils;

import android.util.Patterns;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.C0799e;
import p073D7.C0802h;
import p073D7.C0811q;
import p279N5.C3870Z;
import p279N5.C3907u;
import p279N5.RunnableC3867W;
import p449Vb.C7087B;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: androidx.work.impl.utils.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9558b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34615a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34616b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34617c;

    public /* synthetic */ C9558b(Object obj, int i10, Object obj2) {
        this.f34615a = i10;
        this.f34616b = obj;
        this.f34617c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        char c10 = 1;
        Object obj = this.f34617c;
        Object obj2 = this.f34616b;
        switch (this.f34615a) {
            case 0:
                C3870Z c3870z = (C3870Z) obj2;
                WorkDatabase workDatabase = c3870z.f13175c;
                C19981l.m26524f(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new RunnableC3867W(workDatabase, (String) obj, c3870z, c10 == true ? 1 : 0));
                C3907u.m5984b(c3870z.f13174b, c3870z.f13175c, c3870z.f13177e);
                return Unit.f64582a;
            case 1:
                int i10 = AddNewMemberFragment.f44502g;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                String target = ((AddNewMemberViewModel.C12531c) interfaceC25623t0.getValue()).f44687a;
                C19981l.m26525g(target, "target");
                if (target.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(target).matches()) {
                    ((AddNewMemberFragment) obj2).m16370y1(((AddNewMemberViewModel.C12531c) interfaceC25623t0.getValue()).f44687a, ((AddNewMemberViewModel.C12531c) interfaceC25623t0.getValue()).f44687a);
                }
                return Unit.f64582a;
            case 2:
                int i11 = IcloudMemberInviteOptionsFragment.f44656f;
                ((C7087B) obj2).invoke((IcloudMemberInviteOptionsFragment.EnumC12513a) obj);
                return Unit.f64582a;
            case 3:
                return NewPlaylistFragment.onActionItemClicked$lambda$15((NewPlaylistFragment) obj2, (DialogHostFragment.C10659a) obj);
            case 4:
                return Float.valueOf(((Number) ((InterfaceC25516D1) obj).getValue()).floatValue() * ((Number) ((InterfaceC25516D1) obj2).getValue()).floatValue());
            default:
                C0799e c0799e = (C0799e) ((C0811q) obj2).f2740a.getValue();
                if (c0799e != null) {
                    C0802h row = (C0802h) obj;
                    C19981l.m26525g(row, "row");
                    z10 = c0799e.f2687a.contains(row.f2693a);
                }
                return Boolean.valueOf(z10);
        }
    }
}
