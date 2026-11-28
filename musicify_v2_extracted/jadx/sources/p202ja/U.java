package p202ja;

import Ma.b;
import Qj.x0;
import android.content.Context;
import android.content.res.Resources;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4153i;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference<Boolean> f60579a = new AtomicReference<>(null);

    public static final boolean a() {
        boolean zBooleanValue;
        AtomicReference<Boolean> atomicReference = f60579a;
        Boolean bool = atomicReference.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            L0 l10 = L0.f60507a;
            zBooleanValue = ((Boolean) L0.a().d(L0.f60519n, Boolean.TRUE)).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        while (!atomicReference.compareAndSet(null, boolValueOf) && atomicReference.get() == null) {
        }
        Boolean bool2 = atomicReference.get();
        return bool2 != null ? bool2.booleanValue() : zBooleanValue;
    }

    public static final boolean b(Context context) {
        Object objA;
        boolean zE;
        l.g(context, "context");
        Resources resources = context.getResources();
        String string = resources.getString(R.string.KEY_PREFERENCE_FILE_APPLICATION);
        l.f(string, "getString(...)");
        String string2 = context.getSharedPreferences(string, 0).getString(resources.getString(R.string.allow_explicit_content), null);
        if (string2 == null) {
            int i10 = C4153i.i();
            if (i10 != 1) {
                if (i10 == 2 && (!(zE = L0.e()) || (zE && c()))) {
                    L0.g(C4153i.z());
                }
            } else if (L0.e() && c()) {
                L0.g(true);
            }
        } else {
            try {
                objA = b.a.valueOf(string2);
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            b.a aVar = (b.a) (objA instanceof q.a ? null : objA);
            if (aVar != null) {
                L0.g(aVar == b.a.ALLOW);
            } else {
                c();
                L0.g(c());
            }
        }
        return c();
    }

    public static final boolean c() {
        if (!((Boolean) ((x0) L0.f60523r.getValue()).getValue()).booleanValue() && C4153i.i() != 2) {
            return a();
        }
        boolean zA = a();
        return ((Boolean) L0.a().d(L0.f60509c, Boolean.valueOf(zA))).booleanValue();
    }

    public static final void d(boolean z10) {
        f60579a.set(Boolean.valueOf(z10));
        L0 l10 = L0.f60507a;
        L0.a().h(L0.f60519n, Boolean.valueOf(z10));
    }
}
