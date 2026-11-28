package p779nb;

import android.os.Bundle;
import com.apple.android.music.library3.C12952T0;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p106Ei.C1116L;
import p292Nj.C4111l;
import p456Vi.C7225E;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p974yb.C25369a;
import p974yb.C25371c;
import p974yb.C25372d;

/* JADX INFO: renamed from: nb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20779a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f67459a = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: nb.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Authenticating;
        public static final a Completed;
        public static final a NotStarted;

        static {
            a aVar = new a("NotStarted", 0);
            NotStarted = aVar;
            a aVar2 = new a("Authenticating", 1);
            Authenticating = aVar2;
            a aVar3 = new a("Completed", 2);
            Completed = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo24813a(String str);

    /* JADX INFO: renamed from: b */
    public abstract void mo24814b(a aVar);

    /* JADX INFO: renamed from: c */
    public abstract void mo24815c(C25369a c25369a, Bundle bundle, C12952T0 c12952t0);

    /* JADX INFO: renamed from: d */
    public abstract void mo24816d(C25371c c25371c, InterfaceC21233l<? super C25372d, Unit> interfaceC21233l);

    /* JADX INFO: renamed from: e */
    public abstract Object mo24817e(AbstractC18775c abstractC18775c);

    /* JADX INFO: renamed from: f */
    public final Object m27367f(C25369a c25369a, Bundle bundle, AbstractC18775c abstractC18775c) {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        c4111l.m6247u(new C1116L(c4111l, 2));
        mo24815c(c25369a, bundle, new C12952T0(c4111l, 1));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: g */
    public final Object m27368g(C25371c c25371c, AbstractC18775c abstractC18775c) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        c4111l.m6247u(C20780b.f67460a);
        mo24816d(c25371c, new C7225E(c4111l, 1));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
