package K;

import com.apple.android.music.R;
import com.apple.android.music.room.IdRoomFragment;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import fk.C4958b0;
import kotlin.Unit;
import p242la.C5328d;
import p466x0.C6752v;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: K.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1524b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9579b;

    public /* synthetic */ C1524b(Object obj, int i10) {
        this.f9578a = i10;
        this.f9579b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        float fG;
        Object obj = this.f9579b;
        switch (this.f9578a) {
            case 0:
                ((AbstractC1526c) obj).f9589Y.invoke();
                return Boolean.TRUE;
            case 1:
                int i10 = IdRoomFragment.f48575h;
                return new IdRoomFragment.a(((IdRoomFragment) obj).getArguments());
            case 2:
                return HTTPResponse.body_delegate$lambda$0((HTTPResponse) obj);
            case 3:
                C4958b0 c4958b0 = (C4958b0) obj;
                return Integer.valueOf(O2.j.h(c4958b0, (p088dk.e[]) c4958b0.f58307k.getValue()));
            case 4:
                ((C5328d) ((InterfaceC7000t0) obj).getValue()).f63903m.invoke(Integer.valueOf(R.id.share_artist_item));
                return Unit.f62964a;
            case 5:
                ((p331q0.E0) obj).b();
                return Unit.f62964a;
            default:
                C6752v c6752v = (C6752v) obj;
                float fC = c6752v.e().c(c6752v.f82715g.getValue());
                float fC2 = c6752v.e().c(c6752v.f82717i.getValue()) - fC;
                float fAbs = Math.abs(fC2);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fG = 1.0f;
                } else {
                    fG = (c6752v.g() - fC) / fC2;
                    if (fG < 1.0E-6f) {
                        fG = 0.0f;
                    } else if (fG > 0.999999f) {
                        fG = 1.0f;
                    }
                }
                return Float.valueOf(fG);
        }
    }
}
