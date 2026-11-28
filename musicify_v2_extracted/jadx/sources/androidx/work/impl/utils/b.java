package androidx.work.impl.utils;

import N5.C1669u;
import N5.W;
import N5.Z;
import Vb.B;
import android.util.Patterns;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import kotlin.Unit;
import p506z0.D1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34096c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f34094a = i10;
        this.f34095b = obj;
        this.f34096c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        char c10 = 1;
        Object obj = this.f34096c;
        Object obj2 = this.f34095b;
        switch (this.f34094a) {
            case 0:
                Z z11 = (Z) obj2;
                WorkDatabase workDatabase = z11.f13011c;
                kotlin.jvm.internal.l.f(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new W(workDatabase, (String) obj, z11, c10 == true ? 1 : 0));
                C1669u.b(z11.f13010b, z11.f13011c, z11.f13013e);
                return Unit.f62964a;
            case 1:
                int i10 = AddNewMemberFragment.f43284g;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                String target = ((AddNewMemberViewModel.c) interfaceC7000t0.getValue()).f43469a;
                kotlin.jvm.internal.l.g(target, "target");
                if (target.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(target).matches()) {
                    ((AddNewMemberFragment) obj2).y1(((AddNewMemberViewModel.c) interfaceC7000t0.getValue()).f43469a, ((AddNewMemberViewModel.c) interfaceC7000t0.getValue()).f43469a);
                }
                return Unit.f62964a;
            case 2:
                int i11 = IcloudMemberInviteOptionsFragment.f43438f;
                ((B) obj2).invoke((IcloudMemberInviteOptionsFragment.a) obj);
                return Unit.f62964a;
            case 3:
                return NewPlaylistFragment.onActionItemClicked$lambda$15((NewPlaylistFragment) obj2, (DialogHostFragment.a) obj);
            case 4:
                return Float.valueOf(((Number) ((D1) obj).getValue()).floatValue() * ((Number) ((D1) obj2).getValue()).floatValue());
            default:
                D7.e eVar = (D7.e) ((D7.q) obj2).f2738a.getValue();
                if (eVar != null) {
                    D7.h row = (D7.h) obj;
                    kotlin.jvm.internal.l.g(row, "row");
                    z10 = eVar.f2685a.contains(row.f2691a);
                }
                return Boolean.valueOf(z10);
        }
    }
}
