package mc;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p712ja.C19439h1;
import p722k.ActivityC19609d;
import p751lf.C20387a;
import p843r2.C22900a;

/* JADX INFO: renamed from: mc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lmc/n;", "Lk/d;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractActivityC20639n extends ActivityC19609d {

    /* JADX INFO: renamed from: d0 */
    public int f67050d0;

    /* JADX INFO: renamed from: e0 */
    public final Bundle f67051e0 = new Bundle();

    /* JADX INFO: renamed from: S */
    public abstract ComponentCallbacksC9028o mo19504S();

    /* JADX INFO: renamed from: T */
    public abstract String mo19505T();

    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        int resourceId;
        Window window;
        Resources.Theme theme;
        View viewPeekDecorView;
        Context context;
        Locale locale;
        C20387a.c cVar;
        super.onCreate(bundle);
        Integer num = 0;
        setResult(0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            int[] iArr = C20387a.f66118a;
            if (i10 >= 31) {
                int i11 = C22900a.f76381a;
                if (i10 >= 33) {
                    TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(C20387a.f66118a);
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
                    C19981l.m26524f(CODENAME, "CODENAME");
                    if ("REL".equals(CODENAME)) {
                        String str = Build.MANUFACTURER;
                        locale = Locale.ROOT;
                        cVar = C20387a.f66119b.get(str.toLowerCase(locale));
                        if (cVar == null) {
                            cVar = C20387a.f66120c.get(Build.BRAND.toLowerCase(locale));
                        }
                        if (cVar != null && cVar.mo26861a()) {
                            TypedArray typedArrayObtainStyledAttributes2 = obtainStyledAttributes(C20387a.f66118a);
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
                        C19981l.m26524f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        Integer num2 = upperCase.equals("BAKLAVA") ? num : null;
                        String upperCase2 = "Tiramisu".toUpperCase(locale2);
                        C19981l.m26524f(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        num = upperCase2.equals("BAKLAVA") ? 0 : null;
                        if (num2 == null || num == null) {
                            if (num2 == null && num == null) {
                                String upperCase3 = CODENAME.toUpperCase(locale2);
                                C19981l.m26524f(upperCase3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                                String upperCase4 = "Tiramisu".toUpperCase(locale2);
                                C19981l.m26524f(upperCase4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                                if (upperCase3.compareTo(upperCase4) < 0) {
                                    String str2 = Build.MANUFACTURER;
                                    locale = Locale.ROOT;
                                    cVar = C20387a.f66119b.get(str2.toLowerCase(locale));
                                    if (cVar == null) {
                                        cVar = C20387a.f66120c.get(Build.BRAND.toLowerCase(locale));
                                    }
                                    if (cVar != null) {
                                    }
                                }
                            } else if (num2 == null) {
                                String str3 = Build.MANUFACTURER;
                                locale = Locale.ROOT;
                                cVar = C20387a.f66119b.get(str3.toLowerCase(locale));
                                if (cVar == null) {
                                    cVar = C20387a.f66120c.get(Build.BRAND.toLowerCase(locale));
                                }
                                if (cVar != null) {
                                }
                            }
                        } else if (num2.intValue() < num.intValue()) {
                            String str4 = Build.MANUFACTURER;
                            locale = Locale.ROOT;
                            cVar = C20387a.f66119b.get(str4.toLowerCase(locale));
                            if (cVar == null) {
                                cVar = C20387a.f66120c.get(Build.BRAND.toLowerCase(locale));
                            }
                            if (cVar != null) {
                            }
                        }
                        TypedArray typedArrayObtainStyledAttributes3 = obtainStyledAttributes(C20387a.f66118a);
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
                    cVar = C20387a.f66119b.get(str5.toLowerCase(locale));
                    if (cVar == null) {
                        cVar = C20387a.f66120c.get(Build.BRAND.toLowerCase(locale));
                    }
                    if (cVar != null) {
                        TypedArray typedArrayObtainStyledAttributes4 = obtainStyledAttributes(C20387a.f66118a);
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
        this.f67050d0 = i12;
        if (i12 == 0) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R.layout.activity_base_appwidget_config);
        int i13 = this.f67050d0;
        Bundle bundle2 = this.f67051e0;
        bundle2.putInt("appWidgetId", i13);
        bundle2.putString("toolbar-title", mo19505T());
        if (bundle == null) {
            ComponentCallbacksC9028o componentCallbacksC9028oMo19504S = mo19504S();
            componentCallbacksC9028oMo19504S.setArguments(bundle2);
            if (m12337M().m12166Q()) {
                return;
            }
            C8990H c8990hM12337M = m12337M();
            c8990hM12337M.getClass();
            C9008a c9008a = new C9008a(c8990hM12337M);
            c9008a.m12269e(R.id.appwidget_fragment_container, componentCallbacksC9028oMo19504S, null);
            c9008a.m12297h(false);
        }
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        super.onStart();
        AtomicReference<Boolean> atomicReference = C19439h1.f62415g;
        Boolean bool = Boolean.TRUE;
        atomicReference.set(bool);
        C19439h1.m25787c().m25683h(C19439h1.f62413e, bool);
    }
}
