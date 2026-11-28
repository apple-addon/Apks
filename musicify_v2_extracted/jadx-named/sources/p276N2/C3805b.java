package p276N2;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p204Jc.C2859a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: N2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3805b extends AbstractC19983n implements InterfaceC21222a<File> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f12817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3806c f12818b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3805b(Context context, C3806c c3806c) {
        super(0);
        this.f12817a = context;
        this.f12818b = c3806c;
    }

    @Override // p803oi.InterfaceC21222a
    public final File invoke() {
        Context applicationContext = this.f12817a;
        C19981l.m26524f(applicationContext, "applicationContext");
        return C2859a.m4706d(applicationContext, this.f12818b.f12819a);
    }
}
