package ve;

import android.os.IBinder;
import java.lang.reflect.Field;
import ne.C20856m;
import p047C3.C0517c0;

/* JADX INFO: renamed from: ve.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC23744b<T> extends InterfaceC23743a.a {

    /* JADX INFO: renamed from: f */
    public final Object f79423f;

    public BinderC23744b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper");
        this.f79423f = obj;
    }

    /* JADX INFO: renamed from: j1 */
    public static <T> T m30098j1(InterfaceC23743a interfaceC23743a) {
        if (interfaceC23743a instanceof BinderC23744b) {
            return (T) ((BinderC23744b) interfaceC23743a).f79423f;
        }
        IBinder iBinderAsBinder = interfaceC23743a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            throw new IllegalArgumentException(C0517c0.m955a(length, "Unexpected number of IObjectWrapper declared fields: ", new StringBuilder(String.valueOf(length).length() + 53)));
        }
        C20856m.m27427h(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }
}
