package p212K;

import com.apple.android.music.R;
import com.apple.android.music.room.IdRoomFragment;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import dk.InterfaceC18177e;
import fk.C18540b0;
import kotlin.Unit;
import la.C20227d;
import p296O2.C4315j;
import p803oi.InterfaceC21222a;
import p822q0.InterfaceC21738E0;
import p941x0.C24841v;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: K.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2995b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9690a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9691b;

    public /* synthetic */ C2995b(Object obj, int i10) {
        this.f9690a = i10;
        this.f9691b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        float fM30893g;
        Object obj = this.f9691b;
        switch (this.f9690a) {
            case 0:
                ((AbstractC2998c) obj).f9701Y.invoke();
                return Boolean.TRUE;
            case 1:
                int i10 = IdRoomFragment.f49935h;
                return new IdRoomFragment.C14539a(((IdRoomFragment) obj).getArguments());
            case 2:
                return HTTPResponse.body_delegate$lambda$0((HTTPResponse) obj);
            case 3:
                C18540b0 c18540b0 = (C18540b0) obj;
                return Integer.valueOf(C4315j.m6553h(c18540b0, (InterfaceC18177e[]) c18540b0.f59857k.getValue()));
            case 4:
                ((C20227d) ((InterfaceC25623t0) obj).getValue()).f65538m.invoke(Integer.valueOf(R.id.share_artist_item));
                return Unit.f64582a;
            case 5:
                ((InterfaceC21738E0) obj).m28463b();
                return Unit.f64582a;
            default:
                C24841v c24841v = (C24841v) obj;
                float fMo30878c = c24841v.m30891e().mo30878c(c24841v.f84562g.getValue());
                float fMo30878c2 = c24841v.m30891e().mo30878c(c24841v.f84564i.getValue()) - fMo30878c;
                float fAbs = Math.abs(fMo30878c2);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fM30893g = 1.0f;
                } else {
                    fM30893g = (c24841v.m30893g() - fMo30878c) / fMo30878c2;
                    if (fM30893g < 1.0E-6f) {
                        fM30893g = 0.0f;
                    } else if (fM30893g > 0.999999f) {
                        fM30893g = 1.0f;
                    }
                }
                return Float.valueOf(fM30893g);
        }
    }
}
