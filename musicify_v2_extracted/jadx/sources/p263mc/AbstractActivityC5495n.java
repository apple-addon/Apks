package p263mc;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.H;
import com.apple.android.music.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p202ja.h1;
import p212k.d;
import p246lf.a;

/* JADX INFO: renamed from: mc.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmc/n;", "Lk/d;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractActivityC5495n extends d {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f65396d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Bundle f65397e0 = new Bundle();

    public abstract ComponentCallbacksC2867o S();

    public abstract String T();

    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        int resourceId;
        Window window;
        Resources.Theme theme;
        View viewPeekDecorView;
        Context context;
        Locale locale;
        a.c cVar;
        super.onCreate(bundle);
        Integer num = 0;
        setResult(0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            int[] iArr = a.f64473a;
            if (i10 >= 31) {
                int i11 = p352r2.a.f74663a;
                if (i10 >= 33) {
                    TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(a.f64473a);
                    resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    getTheme().applyStyle(resourceId, true);
                    window = getWindow();
                    if (window != null || (viewPeekDecorView = window.peekDecorView()) == null || (context = viewPeekDecorView.getContext()) == null) {
                        theme = null;
                    } else {
                        theme = context.getTheme();
                    }
                    if (theme != null) {
                        theme.applyStyle(resourceId, true);
                    }
                } else if (i10 >= 32) {
                    String CODENAME = Build.VERSION.CODENAME;
                    l.f(CODENAME, "CODENAME");
                    if ("REL".equals(CODENAME)) {
                        String str = Build.MANUFACTURER;
                        locale = Locale.ROOT;
                        cVar = a.f64474b.get(str.toLowerCase(locale));
                        if (cVar == null) {
                            cVar = a.f64475c.get(Build.BRAND.toLowerCase(locale));
                        }
                        if (cVar != null && cVar.a()) {
                            TypedArray typedArrayObtainStyledAttributes2 = obtainStyledAttributes(a.f64473a);
                            resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                            typedArrayObtainStyledAttributes2.recycle();
                            getTheme().applyStyle(resourceId, true);
                            window = getWindow();
                            if (window != null) {
                                theme = null;
                            } else {
                                theme = null;
                            }
                            if (theme != null) {
                                theme.applyStyle(resourceId, true);
                            }
                        }
                    } else {
                        Locale locale2 = Locale.ROOT;
                        String upperCase = CODENAME.toUpperCase(locale2);
                        l.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        Integer num2 = upperCase.equals("BAKLAVA") ? num : null;
                        String upperCase2 = "Tiramisu".toUpperCase(locale2);
                        l.f(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        num = upperCase2.equals("BAKLAVA") ? 0 : null;
                        if (num2 == null || num == null) {
                            if (num2 == null && num == null) {
                                String upperCase3 = CODENAME.toUpperCase(locale2);
                                l.f(upperCase3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                                String upperCase4 = "Tiramisu".toUpperCase(locale2);
                                l.f(upperCase4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                                if (upperCase3.compareTo(upperCase4) < 0) {
                                    String str2 = Build.MANUFACTURER;
                                    locale = Locale.ROOT;
                                    cVar = a.f64474b.get(str2.toLowerCase(locale));
                                    if (cVar == null) {
                                        cVar = a.f64475c.get(Build.BRAND.toLowerCase(locale));
                                    }
                                    if (cVar != null) {
                                    }
                                }
                            } else if (num2 == null) {
                                String str3 = Build.MANUFACTURER;
                                locale = Locale.ROOT;
                                cVar = a.f64474b.get(str3.toLowerCase(locale));
                                if (cVar == null) {
                                    cVar = a.f64475c.get(Build.BRAND.toLowerCase(locale));
                                }
                                if (cVar != null) {
                                }
                            }
                        } else if (num2.intValue() < num.intValue()) {
                            String str4 = Build.MANUFACTURER;
                            locale = Locale.ROOT;
                            cVar = a.f64474b.get(str4.toLowerCase(locale));
                            if (cVar == null) {
                                cVar = a.f64475c.get(Build.BRAND.toLowerCase(locale));
                            }
                            if (cVar != null) {
                            }
                        }
                        TypedArray typedArrayObtainStyledAttributes3 = obtainStyledAttributes(a.f64473a);
                        resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
                        typedArrayObtainStyledAttributes3.recycle();
                        getTheme().applyStyle(resourceId, true);
                        window = getWindow();
                        if (window != null) {
                            theme = null;
                        } else {
                            theme = null;
                        }
                        if (theme != null) {
                            theme.applyStyle(resourceId, true);
                        }
                    }
                } else {
                    String str5 = Build.MANUFACTURER;
                    locale = Locale.ROOT;
                    cVar = a.f64474b.get(str5.toLowerCase(locale));
                    if (cVar == null) {
                        cVar = a.f64475c.get(Build.BRAND.toLowerCase(locale));
                    }
                    if (cVar != null) {
                        TypedArray typedArrayObtainStyledAttributes4 = obtainStyledAttributes(a.f64473a);
                        resourceId = typedArrayObtainStyledAttributes4.getResourceId(0, 0);
                        typedArrayObtainStyledAttributes4.recycle();
                        getTheme().applyStyle(resourceId, true);
                        window = getWindow();
                        if (window != null) {
                            theme = null;
                        } else {
                            theme = null;
                        }
                        if (theme != null) {
                            theme.applyStyle(resourceId, true);
                        }
                    }
                }
            }
        }
        Intent intent = getIntent();
        int i12 = (intent == null || (extras = intent.getExtras()) == null) ? 0 : extras.getInt("appWidgetId");
        this.f65396d0 = i12;
        if (i12 == 0) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R.layout.activity_base_appwidget_config);
        int i13 = this.f65396d0;
        Bundle bundle2 = this.f65397e0;
        bundle2.putInt("appWidgetId", i13);
        bundle2.putString("toolbar-title", T());
        if (bundle == null) {
            ComponentCallbacksC2867o componentCallbacksC2867oS = S();
            componentCallbacksC2867oS.setArguments(bundle2);
            if (M().Q()) {
                return;
            }
            H hM = M();
            hM.getClass();
            C2853a c2853a = new C2853a(hM);
            c2853a.e(R.id.appwidget_fragment_container, componentCallbacksC2867oS, null);
            c2853a.h(false);
        }
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        super.onStart();
        AtomicReference<Boolean> atomicReference = h1.f60832g;
        Boolean bool = Boolean.TRUE;
        atomicReference.set(bool);
        h1.c().h(h1.f60830e, bool);
    }
}
