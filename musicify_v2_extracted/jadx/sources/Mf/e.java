package Mf;

import Re.Q;
import androidx.lifecycle.b0;
import com.google.android.gms.internal.measurement.C4;
import com.google.android.gms.internal.measurement.F4;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Q, jk.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f12487b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12488a;

    public /* synthetic */ e(int i10) {
        this.f12488a = i10;
    }

    public static float d(float f10) {
        return f10 >= 0.0f ? (float) Math.pow(f10, 0.33333334f) : -((float) Math.pow(-f10, 0.33333334f));
    }

    public static b0 e(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "));
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                kotlin.jvm.internal.l.d(objNewInstance);
                return (b0) objNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e11);
            }
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e12);
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f12488a) {
            case 2:
                return Boolean.valueOf(((F4) C4.f53421b.get()).a());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).g());
        }
    }

    @Override // jk.m
    public List b(jk.u url) {
        kotlin.jvm.internal.l.g(url, "url");
        return x.f36258a;
    }

    @Override // jk.m
    public void c(jk.u url, List list) {
        kotlin.jvm.internal.l.g(url, "url");
    }
}
