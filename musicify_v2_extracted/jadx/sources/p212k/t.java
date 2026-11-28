package p212k;

import F.b0;
import H.C1151a;
import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View;
import androidx.appcompat.widget.AppCompatRadioButton;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p330q.A;
import p330q.C5724c;
import p330q.C5726e;
import p330q.C5727f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f61663b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f61664c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f61665d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0<String, Constructor<? extends View>> f61666e = new b0<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f61667a = new Object[2];

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f61668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f61669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Method f61670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Context f61671d;

        public a(View view, String str) {
            this.f61668a = view;
            this.f61669b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            Method method;
            if (this.f61670c != null) {
                break;
            }
            View view2 = this.f61668a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f61669b;
                if (context == null) {
                    int id2 = view2.getId();
                    if (id2 == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                    }
                    StringBuilder sbH = C1151a.h("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbH.append(view2.getClass());
                    sbH.append(str);
                    throw new IllegalStateException(sbH.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f61670c = method;
                        this.f61671d = context;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            try {
                this.f61670c.invoke(this.f61671d, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    public C5724c a(Context context, AttributeSet attributeSet) {
        return new C5724c(context, attributeSet);
    }

    public C5726e b(Context context, AttributeSet attributeSet) {
        return new C5726e(context, attributeSet);
    }

    public C5727f c(Context context, AttributeSet attributeSet) {
        return new C5727f(context, attributeSet);
    }

    public AppCompatRadioButton d(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    public A e(Context context, AttributeSet attributeSet) {
        return new A(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String strConcat;
        b0<String, Constructor<? extends View>> b0Var = f61666e;
        Constructor<? extends View> constructor = b0Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f61663b);
            b0Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f61667a);
    }
}
