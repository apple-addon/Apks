package p628f;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;
import p984z0.C25532J;
import p984z0.InterfaceC25514D;

/* JADX INFO: renamed from: f.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18348g {

    /* JADX INFO: renamed from: a */
    public static final C25532J f58979a = new C25532J(a.f58980a);

    /* JADX INFO: renamed from: f.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC25514D, Activity> {

        /* JADX INFO: renamed from: a */
        public static final a f58980a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final Activity invoke(InterfaceC25514D interfaceC25514D) {
            Context baseContext = (Context) interfaceC25514D.mo31679n(AndroidCompositionLocals_androidKt.f30409b);
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof Activity) {
                    return (Activity) baseContext;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            baseContext = null;
            return (Activity) baseContext;
        }
    }
}
