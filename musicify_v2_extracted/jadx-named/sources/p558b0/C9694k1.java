package p558b0;

import bi.C10085x;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p067D1.AbstractC0751f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p985z1.C25643A;
import p985z1.C25665X;
import p985z1.C25666Y;
import p985z1.C25672c;
import p985z1.C25689t;

/* JADX INFO: renamed from: b0.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9694k1 {

    /* JADX INFO: renamed from: a */
    public final C25672c f35096a;

    /* JADX INFO: renamed from: b */
    public final C25665X f35097b;

    /* JADX INFO: renamed from: c */
    public final int f35098c;

    /* JADX INFO: renamed from: d */
    public final int f35099d;

    /* JADX INFO: renamed from: e */
    public final boolean f35100e;

    /* JADX INFO: renamed from: f */
    public final int f35101f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC4289c f35102g;

    /* JADX INFO: renamed from: h */
    public final AbstractC0751f.a f35103h;

    /* JADX INFO: renamed from: i */
    public final List<C25672c.d<C25643A>> f35104i;

    /* JADX INFO: renamed from: j */
    public C25689t f35105j;

    /* JADX INFO: renamed from: k */
    public EnumC4300n f35106k;

    public C9694k1(C25672c c25672c, C25665X c25665x, boolean z10, InterfaceC4289c interfaceC4289c, AbstractC0751f.a aVar, int i10) {
        C10085x c10085x = C10085x.f36819a;
        this.f35096a = c25672c;
        this.f35097b = c25665x;
        this.f35098c = Log.LOG_LEVEL_OFF;
        this.f35099d = 1;
        this.f35100e = z10;
        this.f35101f = 1;
        this.f35102g = interfaceC4289c;
        this.f35103h = aVar;
        this.f35104i = c10085x;
    }

    /* JADX INFO: renamed from: a */
    public final void m14028a(EnumC4300n enumC4300n) {
        C25689t c25689t = this.f35105j;
        if (c25689t == null || enumC4300n != this.f35106k || c25689t.mo3106a()) {
            this.f35106k = enumC4300n;
            c25689t = new C25689t(this.f35096a, C25666Y.m31999a(this.f35097b, enumC4300n), this.f35104i, this.f35102g, this.f35103h);
        }
        this.f35105j = c25689t;
    }
}
