package p033b9;

import com.apple.android.music.icloud2.fragment.FamilyInviteFragment;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35437c;

    public /* synthetic */ M(Object obj, int i10, Object obj2) {
        this.f35435a = i10;
        this.f35436b = obj;
        this.f35437c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f35437c;
        Object obj2 = this.f35436b;
        switch (this.f35435a) {
            case 0:
                int i10 = FamilyInviteFragment.f43370f;
                ((FamilyInviteFragment) obj2).x1(((FamilyInviteFragment.a) obj).f43373a, false);
                break;
            default:
                ((l) obj2).invoke((String) obj);
                break;
        }
        return Unit.f62964a;
    }
}
