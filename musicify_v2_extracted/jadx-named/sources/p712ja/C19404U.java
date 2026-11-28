package p712ja;

import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import android.content.res.Resources;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15564i;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C19981l;
import p263Ma.C3677b;
import p355Qj.InterfaceC4899x0;

/* JADX INFO: renamed from: ja.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19404U {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference<Boolean> f62155a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: a */
    public static final boolean m25729a() {
        boolean zBooleanValue;
        AtomicReference<Boolean> atomicReference = f62155a;
        Boolean bool = atomicReference.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            C19388L0 c19388l0 = C19388L0.f62081a;
            zBooleanValue = ((Boolean) C19388L0.m25696a().m25679d(C19388L0.f62094n, Boolean.TRUE)).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        while (!atomicReference.compareAndSet(null, boolValueOf) && atomicReference.get() == null) {
        }
        Boolean bool2 = atomicReference.get();
        return bool2 != null ? bool2.booleanValue() : zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m25730b(Context context) {
        Object objM11033a;
        boolean zM25698e;
        C19981l.m26525g(context, "context");
        Resources resources = context.getResources();
        String string = resources.getString(R.string.KEY_PREFERENCE_FILE_APPLICATION);
        C19981l.m26524f(string, "getString(...)");
        String string2 = context.getSharedPreferences(string, 0).getString(resources.getString(R.string.allow_explicit_content), null);
        if (string2 == null) {
            int iM19426i = C15564i.m19426i();
            if (iM19426i != 1) {
                if (iM19426i == 2 && (!(zM25698e = C19388L0.m25698e()) || (zM25698e && m25731c()))) {
                    C19388L0.m25700g(C15564i.m19443z());
                }
            } else if (C19388L0.m25698e() && m25731c()) {
                C19388L0.m25700g(true);
            }
        } else {
            try {
                objM11033a = C3677b.a.valueOf(string2);
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            C3677b.a aVar = (C3677b.a) (objM11033a instanceof C8540q.a ? null : objM11033a);
            if (aVar != null) {
                C19388L0.m25700g(aVar == C3677b.a.ALLOW);
            } else {
                m25731c();
                C19388L0.m25700g(m25731c());
            }
        }
        return m25731c();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25731c() {
        if (!((Boolean) ((InterfaceC4899x0) C19388L0.f62098r.getValue()).getValue()).booleanValue() && C15564i.m19426i() != 2) {
            return m25729a();
        }
        boolean zM25729a = m25729a();
        return ((Boolean) C19388L0.m25696a().m25679d(C19388L0.f62083c, Boolean.valueOf(zM25729a))).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final void m25732d(boolean z10) {
        f62155a.set(Boolean.valueOf(z10));
        C19388L0 c19388l0 = C19388L0.f62081a;
        C19388L0.m25696a().m25683h(C19388L0.f62094n, Boolean.valueOf(z10));
    }
}
