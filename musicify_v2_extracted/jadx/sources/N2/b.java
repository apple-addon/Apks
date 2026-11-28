package N2;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements p308oi.a<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f12664b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, c cVar) {
        super(0);
        this.f12663a = context;
        this.f12664b = cVar;
    }

    @Override // p308oi.a
    public final File invoke() {
        Context applicationContext = this.f12663a;
        l.f(applicationContext, "applicationContext");
        return Jc.a.d(applicationContext, this.f12664b.f12665a);
    }
}
