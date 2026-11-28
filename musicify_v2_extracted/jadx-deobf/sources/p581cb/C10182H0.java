package p581cb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import java.util.ArrayList;
import kotlin.Unit;
import p550ab.C8469c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p822q0.C21753M;
import p822q0.EnumC21755N;

/* JADX INFO: renamed from: cb.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10182H0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37288a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37289b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37290c;

    public /* synthetic */ C10182H0(MediaEntity mediaEntity, InterfaceC21233l interfaceC21233l) {
        this.f37288a = 1;
        this.f37289b = interfaceC21233l;
        this.f37290c = mediaEntity;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37288a) {
            case 0:
                C8469c c8469c = (C8469c) this.f37290c;
                if (c8469c != null) {
                    ((InterfaceC21233l) this.f37289b).invoke(c8469c);
                }
                return Unit.f64582a;
            case 1:
                ((InterfaceC21233l) this.f37289b).invoke((MediaEntity) this.f37290c);
                return Unit.f64582a;
            case 2:
                ((InterfaceC21222a) this.f37290c).invoke();
                ((InterfaceC21222a) this.f37289b).invoke();
                return Unit.f64582a;
            case 3:
                return new C21753M((EnumC21755N) this.f37290c, (InterfaceC21233l) this.f37289b);
            default:
                ((ReplayRoomFragment) this.f37290c).playTracks((ArrayList) this.f37289b, true);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C10182H0(Object obj, int i10, Object obj2) {
        this.f37288a = i10;
        this.f37290c = obj;
        this.f37289b = obj2;
    }
}
