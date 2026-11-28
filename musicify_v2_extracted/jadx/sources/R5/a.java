package R5;

import com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import kotlin.Unit;
import p200j8.C;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16930c;

    public /* synthetic */ a(Object obj, int i10, Object obj2) {
        this.f16928a = i10;
        this.f16929b = obj;
        this.f16930c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f16928a) {
            case 0:
                c cVar = (c) this.f16929b;
                Object obj = (b.a) this.f16930c;
                S5.i<T> iVar = cVar.f16936a;
                iVar.getClass();
                synchronized (iVar.f19130c) {
                    if (iVar.f19131d.remove(obj) && iVar.f19131d.isEmpty()) {
                        iVar.d();
                    }
                    break;
                }
                return Unit.f62964a;
            case 1:
                int i10 = FamilyMemberDetailsFragment.f43384e;
                FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.f16929b;
                familyMemberDetailsFragment.x1().performAction(familyMemberDetailsFragment.t1(), (FamilyMemberDetailsViewModel.b) this.f16930c);
                return Unit.f62964a;
            default:
                ((l) this.f16929b).invoke((C) this.f16930c);
                return Unit.f62964a;
        }
    }
}
