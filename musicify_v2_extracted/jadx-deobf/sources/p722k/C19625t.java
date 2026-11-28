package p722k;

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
import p108F.C1202b0;
import p150H.C1787a;
import p821q.C21673A;
import p821q.C21702c;
import p821q.C21706e;
import p821q.C21708f;

/* JADX INFO: renamed from: k.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C19625t {

    /* JADX INFO: renamed from: b */
    public static final Class<?>[] f63263b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    public static final int[] f63264c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    public static final String[] f63265d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e */
    public static final C1202b0<String, Constructor<? extends View>> f63266e = new C1202b0<>();

    /* JADX INFO: renamed from: a */
    public final Object[] f63267a = new Object[2];

    /* JADX INFO: renamed from: k.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final View f63268a;

        /* JADX INFO: renamed from: b */
        public final String f63269b;

        /* JADX INFO: renamed from: c */
        public Method f63270c;

        /* JADX INFO: renamed from: d */
        public Context f63271d;

        public a(View view, String str) {
            this.f63268a = view;
            this.f63269b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            Method method;
            if (this.f63270c != null) {
                break;
            }
            View view2 = this.f63268a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f63269b;
                if (context == null) {
                    int id2 = view2.getId();
                    if (id2 == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                    }
                    StringBuilder sbM3022h = C1787a.m3022h("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbM3022h.append(view2.getClass());
                    sbM3022h.append(str);
                    throw new IllegalStateException(sbM3022h.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f63270c = method;
                        this.f63271d = context;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            try {
                this.f63270c.invoke(this.f63271d, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C21702c mo22577a(Context context, AttributeSet attributeSet) {
        return new C21702c(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    public C21706e mo22578b(Context context, AttributeSet attributeSet) {
        return new C21706e(context, attributeSet);
    }

    /* JADX INFO: renamed from: c */
    public C21708f mo22579c(Context context, AttributeSet attributeSet) {
        return new C21708f(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    public AppCompatRadioButton mo22580d(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    public C21673A mo22581e(Context context, AttributeSet attributeSet) {
        return new C21673A(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    public final View m26170f(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String strConcat;
        C1202b0<String, Constructor<? extends View>> c1202b0 = f63266e;
        Constructor<? extends View> constructor = c1202b0.get(str);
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
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f63263b);
            c1202b0.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f63267a);
    }
}
