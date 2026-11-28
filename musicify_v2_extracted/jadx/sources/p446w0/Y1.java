package p446w0;

import H0.h;
import Rb.n;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p036bc.a;
import p308oi.p;
import p411u1.c;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f78793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f78794c;

    public /* synthetic */ Y1(Object obj, int i10, Object obj2) {
        this.f78792a = i10;
        this.f78793b = obj;
        this.f78794c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f78792a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    S5.a(((n6) this.f78793b).f79458j, (h) this.f78794c, interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    R1.b(c.a(R.drawable.ic_nowplaying_drag_handle, interfaceC6988n2, 6), ((Context) this.f78793b).getString(R.string.ax_drag_instructions_with_title, ((MediaEntity) this.f78794c).getTitle()), null, ((a) interfaceC6988n2.y(n.f17009d)).f35619F, interfaceC6988n2, 8, 4);
                }
                break;
        }
        return Unit.f62964a;
    }
}
