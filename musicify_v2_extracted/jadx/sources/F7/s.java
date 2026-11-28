package F7;

import android.app.RemoteAction;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4018b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f4017a = i10;
        this.f4018b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        boolean z10;
        Object obj3 = this.f4018b;
        switch (this.f4017a) {
            case 0:
                D7.u.a state = (D7.u.a) obj2;
                kotlin.jvm.internal.l.g((String) obj, "<unused var>");
                kotlin.jvm.internal.l.g(state, "state");
                if (((x) obj3).f4027b.hasNetworkConnection()) {
                    z10 = false;
                } else {
                    D7.o.f2721a.getClass();
                    if (kotlin.jvm.internal.l.c(state.f2746a, D7.o.b.f2728f)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                return D7.u.a.a(state, null, null, false, false, false, z10, 31);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                kotlin.jvm.internal.l.g(entities, "entities");
                int i10 = SocialProfileFragment.f50066g;
                ((SocialProfileFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                return Unit.f62964a;
            default:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                ((Integer) obj2).getClass();
                interfaceC6988n.P(-1376593684);
                String string = ((RemoteAction) obj3).getTitle().toString();
                interfaceC6988n.J();
                return string;
        }
    }
}
