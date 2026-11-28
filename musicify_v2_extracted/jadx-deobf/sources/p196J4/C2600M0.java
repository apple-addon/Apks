package p196J4;

import android.content.Context;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p812p5.InterfaceC21519c;
import p826q5.C21851e;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2600M0 implements C0549w.a, InterfaceC21519c.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8276a;

    public /* synthetic */ C2600M0(Object obj) {
        this.f8276a = obj;
    }

    @Override // p812p5.InterfaceC21519c.c
    /* JADX INFO: renamed from: a */
    public InterfaceC21519c mo4239a(InterfaceC21519c.b bVar) {
        Context context = (Context) this.f8276a;
        InterfaceC21519c.a callback = bVar.f69787c;
        C19981l.m26525g(callback, "callback");
        String str = bVar.f69786b;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new C21851e(context, str, callback, true, true);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onCues(((C2745m4) this.f8276a).f8916r.f853a);
    }
}
