package p268Mf;

import androidx.lifecycle.AbstractC9159b0;
import bi.C10085x;
import com.google.android.gms.internal.measurement.C16949C4;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC16970F4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p371Re.InterfaceC5193Q;
import p721jk.C19600u;
import p721jk.InterfaceC19592m;

/* JADX INFO: renamed from: Mf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3725e implements InterfaceC5193Q, InterfaceC19592m {

    /* JADX INFO: renamed from: b */
    public static C3723c f12640b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12641a;

    public /* synthetic */ C3725e(int i10) {
        this.f12641a = i10;
    }

    /* JADX INFO: renamed from: d */
    public static float m5743d(float f10) {
        return f10 >= 0.0f ? (float) Math.pow(f10, 0.33333334f) : -((float) Math.pow(-f10, 0.33333334f));
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC9159b0 m5744e(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "));
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                C19981l.m26522d(objNewInstance);
                return (AbstractC9159b0) objNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e11);
            }
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e12);
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f12641a) {
            case 2:
                return Boolean.valueOf(((InterfaceC16970F4) C16949C4.f54862b.get()).mo20797a());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20925g());
        }
    }

    @Override // p721jk.InterfaceC19592m
    /* JADX INFO: renamed from: b */
    public List mo5745b(C19600u url) {
        C19981l.m26525g(url, "url");
        return C10085x.f36819a;
    }

    @Override // p721jk.InterfaceC19592m
    /* JADX INFO: renamed from: c */
    public void mo5746c(C19600u url, List list) {
        C19981l.m26525g(url, "url");
    }
}
