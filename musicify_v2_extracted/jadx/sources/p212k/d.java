package p212k;

import D1.v;
import Ei.N;
import F.C1112u;
import Jc.a;
import W.K;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import p215k2.e;
import p215k2.i;
import p215k2.x;
import p289o.b;
import p289o.g;
import p330q.C5731j;
import p330q.c0;
import p352r2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends ActivityC2871t implements e {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public h f61550c0;

    public d() {
        this.f57007d.f61877b.c("androidx:appcompat", new b(this));
        J(new c(this));
    }

    public final f O() {
        if (this.f61550c0 == null) {
            f.c cVar = f.f61551a;
            this.f61550c0 = new h(this, null, this, this);
        }
        return this.f61550c0;
    }

    public final a P() {
        h hVar = (h) O();
        hVar.G();
        return hVar.f61580L;
    }

    public final void Q() {
        a.e(getWindow().getDecorView(), this);
        v.k(getWindow().getDecorView(), this);
        K.h(getWindow().getDecorView(), this);
        N.h(getWindow().getDecorView(), this);
    }

    public boolean R() {
        Intent intentB = i.b(this);
        if (intentB == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentB)) {
            H(intentB);
            return true;
        }
        x xVar = new x(this);
        Intent intentB2 = i.b(this);
        if (intentB2 == null) {
            intentB2 = i.b(this);
        }
        if (intentB2 != null) {
            ComponentName component = intentB2.getComponent();
            if (component == null) {
                component = intentB2.resolveActivity(xVar.f61838b.getPackageManager());
            }
            xVar.e(component);
            xVar.f61837a.add(intentB2);
        }
        xVar.f();
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // p089e.i, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Q();
        O().c(view, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01be  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX WARN: Code duplicated, block: B:81:0x012e  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:0x0158  */
    /* JADX WARN: Code duplicated, block: B:93:0x0167  */
    /* JADX WARN: Code duplicated, block: B:96:0x0176  */
    /* JADX WARN: Code duplicated, block: B:99:0x0185  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        p289o.d dVar;
        float f10;
        float f11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        h hVar = (h) O();
        hVar.f61608r0 = true;
        int i50 = hVar.f61612v0;
        if (i50 == -100) {
            i50 = f.f61552b;
        }
        int I10 = hVar.I(context, i50);
        if (f.i(context) && f.i(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (f.f61559j) {
                    try {
                        f fVar = f.f61553c;
                        if (fVar == null) {
                            if (f.f61554d == null) {
                                f.f61554d = f.a(e.b(context));
                            }
                            if (!f.f61554d.f74669a.f74671a.isEmpty()) {
                                f.f61553c = f.f61554d;
                            }
                        } else if (!fVar.equals(f.f61554d)) {
                            f fVar2 = f.f61553c;
                            f.f61554d = fVar2;
                            e.a(context, fVar2.f74669a.f74671a.toLanguageTags());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else if (!f.f61556f) {
                f.f61551a.execute(new com.google.android.exoplayer2.offline.a(context, 1));
            }
        }
        f fVarV = h.v(context);
        Configuration configuration3 = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(h.z(context, I10, fVarV, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof p289o.d) {
                    try {
                        ((p289o.d) context).a(h.z(context, I10, fVarV, null, false));
                    } catch (IllegalStateException unused2) {
                        if (h.f61568M0) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (!configuration.equals(configuration2)) {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f10 = configuration.fontScale;
                                    f11 = configuration2.fontScale;
                                    if (f10 != f11) {
                                        configuration3.fontScale = f11;
                                    }
                                    i10 = configuration.mcc;
                                    i11 = configuration2.mcc;
                                    if (i10 != i11) {
                                        configuration3.mcc = i11;
                                    }
                                    i12 = configuration.mnc;
                                    i13 = configuration2.mnc;
                                    if (i12 != i13) {
                                        configuration3.mnc = i13;
                                    }
                                    h.f.a(configuration, configuration2, configuration3);
                                    i14 = configuration.touchscreen;
                                    i15 = configuration2.touchscreen;
                                    if (i14 != i15) {
                                        configuration3.touchscreen = i15;
                                    }
                                    i16 = configuration.keyboard;
                                    i17 = configuration2.keyboard;
                                    if (i16 != i17) {
                                        configuration3.keyboard = i17;
                                    }
                                    i18 = configuration.keyboardHidden;
                                    i19 = configuration2.keyboardHidden;
                                    if (i18 != i19) {
                                        configuration3.keyboardHidden = i19;
                                    }
                                    i20 = configuration.navigation;
                                    i21 = configuration2.navigation;
                                    if (i20 != i21) {
                                        configuration3.navigation = i21;
                                    }
                                    i22 = configuration.navigationHidden;
                                    i23 = configuration2.navigationHidden;
                                    if (i22 != i23) {
                                        configuration3.navigationHidden = i23;
                                    }
                                    i24 = configuration.orientation;
                                    i25 = configuration2.orientation;
                                    if (i24 != i25) {
                                        configuration3.orientation = i25;
                                    }
                                    i26 = configuration.screenLayout & 15;
                                    i27 = configuration2.screenLayout & 15;
                                    if (i26 != i27) {
                                        configuration3.screenLayout |= i27;
                                    }
                                    i28 = configuration.screenLayout & 192;
                                    i29 = configuration2.screenLayout & 192;
                                    if (i28 != i29) {
                                        configuration3.screenLayout |= i29;
                                    }
                                    i30 = configuration.screenLayout & 48;
                                    i31 = configuration2.screenLayout & 48;
                                    if (i30 != i31) {
                                        configuration3.screenLayout |= i31;
                                    }
                                    i32 = configuration.screenLayout & 768;
                                    i33 = configuration2.screenLayout & 768;
                                    if (i32 != i33) {
                                        configuration3.screenLayout |= i33;
                                    }
                                    i34 = configuration.colorMode & 3;
                                    i35 = configuration2.colorMode & 3;
                                    if (i34 != i35) {
                                        configuration3.colorMode |= i35;
                                    }
                                    i36 = configuration.colorMode & 12;
                                    i37 = configuration2.colorMode & 12;
                                    if (i36 != i37) {
                                        configuration3.colorMode |= i37;
                                    }
                                    i38 = configuration.uiMode & 15;
                                    i39 = configuration2.uiMode & 15;
                                    if (i38 != i39) {
                                        configuration3.uiMode |= i39;
                                    }
                                    i40 = configuration.uiMode & 48;
                                    i41 = configuration2.uiMode & 48;
                                    if (i40 != i41) {
                                        configuration3.uiMode |= i41;
                                    }
                                    i42 = configuration.screenWidthDp;
                                    i43 = configuration2.screenWidthDp;
                                    if (i42 != i43) {
                                        configuration3.screenWidthDp = i43;
                                    }
                                    i44 = configuration.screenHeightDp;
                                    i45 = configuration2.screenHeightDp;
                                    if (i44 != i45) {
                                        configuration3.screenHeightDp = i45;
                                    }
                                    i46 = configuration.smallestScreenWidthDp;
                                    i47 = configuration2.smallestScreenWidthDp;
                                    if (i46 != i47) {
                                        configuration3.smallestScreenWidthDp = i47;
                                    }
                                    i48 = configuration.densityDpi;
                                    i49 = configuration2.densityDpi;
                                    if (i48 != i49) {
                                        configuration3.densityDpi = i49;
                                    }
                                }
                            }
                            Configuration configurationZ = h.z(context, I10, fVarV, configuration3, true);
                            dVar = new p289o.d(context, R.style.Theme_AppCompat_Empty);
                            dVar.a(configurationZ);
                            try {
                                if (context.getTheme() != null) {
                                    dVar.getTheme().rebase();
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = dVar;
                        }
                    }
                } else if (h.f61568M0) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f10 = configuration.fontScale;
                            f11 = configuration2.fontScale;
                            if (f10 != f11) {
                                configuration3.fontScale = f11;
                            }
                            i10 = configuration.mcc;
                            i11 = configuration2.mcc;
                            if (i10 != i11) {
                                configuration3.mcc = i11;
                            }
                            i12 = configuration.mnc;
                            i13 = configuration2.mnc;
                            if (i12 != i13) {
                                configuration3.mnc = i13;
                            }
                            h.f.a(configuration, configuration2, configuration3);
                            i14 = configuration.touchscreen;
                            i15 = configuration2.touchscreen;
                            if (i14 != i15) {
                                configuration3.touchscreen = i15;
                            }
                            i16 = configuration.keyboard;
                            i17 = configuration2.keyboard;
                            if (i16 != i17) {
                                configuration3.keyboard = i17;
                            }
                            i18 = configuration.keyboardHidden;
                            i19 = configuration2.keyboardHidden;
                            if (i18 != i19) {
                                configuration3.keyboardHidden = i19;
                            }
                            i20 = configuration.navigation;
                            i21 = configuration2.navigation;
                            if (i20 != i21) {
                                configuration3.navigation = i21;
                            }
                            i22 = configuration.navigationHidden;
                            i23 = configuration2.navigationHidden;
                            if (i22 != i23) {
                                configuration3.navigationHidden = i23;
                            }
                            i24 = configuration.orientation;
                            i25 = configuration2.orientation;
                            if (i24 != i25) {
                                configuration3.orientation = i25;
                            }
                            i26 = configuration.screenLayout & 15;
                            i27 = configuration2.screenLayout & 15;
                            if (i26 != i27) {
                                configuration3.screenLayout |= i27;
                            }
                            i28 = configuration.screenLayout & 192;
                            i29 = configuration2.screenLayout & 192;
                            if (i28 != i29) {
                                configuration3.screenLayout |= i29;
                            }
                            i30 = configuration.screenLayout & 48;
                            i31 = configuration2.screenLayout & 48;
                            if (i30 != i31) {
                                configuration3.screenLayout |= i31;
                            }
                            i32 = configuration.screenLayout & 768;
                            i33 = configuration2.screenLayout & 768;
                            if (i32 != i33) {
                                configuration3.screenLayout |= i33;
                            }
                            i34 = configuration.colorMode & 3;
                            i35 = configuration2.colorMode & 3;
                            if (i34 != i35) {
                                configuration3.colorMode |= i35;
                            }
                            i36 = configuration.colorMode & 12;
                            i37 = configuration2.colorMode & 12;
                            if (i36 != i37) {
                                configuration3.colorMode |= i37;
                            }
                            i38 = configuration.uiMode & 15;
                            i39 = configuration2.uiMode & 15;
                            if (i38 != i39) {
                                configuration3.uiMode |= i39;
                            }
                            i40 = configuration.uiMode & 48;
                            i41 = configuration2.uiMode & 48;
                            if (i40 != i41) {
                                configuration3.uiMode |= i41;
                            }
                            i42 = configuration.screenWidthDp;
                            i43 = configuration2.screenWidthDp;
                            if (i42 != i43) {
                                configuration3.screenWidthDp = i43;
                            }
                            i44 = configuration.screenHeightDp;
                            i45 = configuration2.screenHeightDp;
                            if (i44 != i45) {
                                configuration3.screenHeightDp = i45;
                            }
                            i46 = configuration.smallestScreenWidthDp;
                            i47 = configuration2.smallestScreenWidthDp;
                            if (i46 != i47) {
                                configuration3.smallestScreenWidthDp = i47;
                            }
                            i48 = configuration.densityDpi;
                            i49 = configuration2.densityDpi;
                            if (i48 != i49) {
                                configuration3.densityDpi = i49;
                            }
                        }
                    }
                    Configuration configurationZ2 = h.z(context, I10, fVarV, configuration3, true);
                    dVar = new p289o.d(context, R.style.Theme_AppCompat_Empty);
                    dVar.a(configurationZ2);
                    if (context.getTheme() != null) {
                        dVar.getTheme().rebase();
                    }
                    context = dVar;
                }
            }
        } else if (context instanceof p289o.d) {
            ((p289o.d) context).a(h.z(context, I10, fVarV, null, false));
        } else if (h.f61568M0) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (!configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f10 = configuration.fontScale;
                    f11 = configuration2.fontScale;
                    if (f10 != f11) {
                        configuration3.fontScale = f11;
                    }
                    i10 = configuration.mcc;
                    i11 = configuration2.mcc;
                    if (i10 != i11) {
                        configuration3.mcc = i11;
                    }
                    i12 = configuration.mnc;
                    i13 = configuration2.mnc;
                    if (i12 != i13) {
                        configuration3.mnc = i13;
                    }
                    h.f.a(configuration, configuration2, configuration3);
                    i14 = configuration.touchscreen;
                    i15 = configuration2.touchscreen;
                    if (i14 != i15) {
                        configuration3.touchscreen = i15;
                    }
                    i16 = configuration.keyboard;
                    i17 = configuration2.keyboard;
                    if (i16 != i17) {
                        configuration3.keyboard = i17;
                    }
                    i18 = configuration.keyboardHidden;
                    i19 = configuration2.keyboardHidden;
                    if (i18 != i19) {
                        configuration3.keyboardHidden = i19;
                    }
                    i20 = configuration.navigation;
                    i21 = configuration2.navigation;
                    if (i20 != i21) {
                        configuration3.navigation = i21;
                    }
                    i22 = configuration.navigationHidden;
                    i23 = configuration2.navigationHidden;
                    if (i22 != i23) {
                        configuration3.navigationHidden = i23;
                    }
                    i24 = configuration.orientation;
                    i25 = configuration2.orientation;
                    if (i24 != i25) {
                        configuration3.orientation = i25;
                    }
                    i26 = configuration.screenLayout & 15;
                    i27 = configuration2.screenLayout & 15;
                    if (i26 != i27) {
                        configuration3.screenLayout |= i27;
                    }
                    i28 = configuration.screenLayout & 192;
                    i29 = configuration2.screenLayout & 192;
                    if (i28 != i29) {
                        configuration3.screenLayout |= i29;
                    }
                    i30 = configuration.screenLayout & 48;
                    i31 = configuration2.screenLayout & 48;
                    if (i30 != i31) {
                        configuration3.screenLayout |= i31;
                    }
                    i32 = configuration.screenLayout & 768;
                    i33 = configuration2.screenLayout & 768;
                    if (i32 != i33) {
                        configuration3.screenLayout |= i33;
                    }
                    i34 = configuration.colorMode & 3;
                    i35 = configuration2.colorMode & 3;
                    if (i34 != i35) {
                        configuration3.colorMode |= i35;
                    }
                    i36 = configuration.colorMode & 12;
                    i37 = configuration2.colorMode & 12;
                    if (i36 != i37) {
                        configuration3.colorMode |= i37;
                    }
                    i38 = configuration.uiMode & 15;
                    i39 = configuration2.uiMode & 15;
                    if (i38 != i39) {
                        configuration3.uiMode |= i39;
                    }
                    i40 = configuration.uiMode & 48;
                    i41 = configuration2.uiMode & 48;
                    if (i40 != i41) {
                        configuration3.uiMode |= i41;
                    }
                    i42 = configuration.screenWidthDp;
                    i43 = configuration2.screenWidthDp;
                    if (i42 != i43) {
                        configuration3.screenWidthDp = i43;
                    }
                    i44 = configuration.screenHeightDp;
                    i45 = configuration2.screenHeightDp;
                    if (i44 != i45) {
                        configuration3.screenHeightDp = i45;
                    }
                    i46 = configuration.smallestScreenWidthDp;
                    i47 = configuration2.smallestScreenWidthDp;
                    if (i46 != i47) {
                        configuration3.smallestScreenWidthDp = i47;
                    }
                    i48 = configuration.densityDpi;
                    i49 = configuration2.densityDpi;
                    if (i48 != i49) {
                        configuration3.densityDpi = i49;
                    }
                }
            }
            Configuration configurationZ3 = h.z(context, I10, fVarV, configuration3, true);
            dVar = new p289o.d(context, R.style.Theme_AppCompat_Empty);
            dVar.a(configurationZ3);
            if (context.getTheme() != null) {
                dVar.getTheme().rebase();
            }
            context = dVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        a aVarP = P();
        if (getWindow().hasFeature(0)) {
            if (aVarP == null || !aVarP.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // p215k2.f, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a aVarP = P();
        if (keyCode == 82 && aVarP != null && aVarP.j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final <T extends View> T findViewById(int i10) {
        return (T) O().e(i10);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        h hVar = (h) O();
        if (hVar.f61581M == null) {
            hVar.G();
            a aVar = hVar.f61580L;
            hVar.f61581M = new g(aVar != null ? aVar.e() : hVar.l);
        }
        return hVar.f61581M;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i10 = c0.f68808a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        O().h();
    }

    @Override // p089e.i, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h hVar = (h) O();
        if (hVar.f61598i0 && hVar.f61592c0) {
            hVar.G();
            a aVar = hVar.f61580L;
            if (aVar != null) {
                aVar.g();
            }
        }
        C5731j c5731jA = C5731j.a();
        Context context = hVar.l;
        synchronized (c5731jA) {
            p330q.N n10 = c5731jA.f68840a;
            synchronized (n10) {
                C1112u<WeakReference<Drawable.ConstantState>> c1112u = n10.f68743b.get(context);
                if (c1112u != null) {
                    c1112u.a();
                }
            }
        }
        hVar.f61611u0 = new Configuration(hVar.l.getResources().getConfiguration());
        hVar.t(false, false);
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        O().k();
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        a aVarP = P();
        if (menuItem.getItemId() != 16908332 || aVarP == null || (aVarP.d() & 4) == 0) {
            return false;
        }
        return R();
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((h) O()).C();
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        h hVar = (h) O();
        hVar.G();
        a aVar = hVar.f61580L;
        if (aVar != null) {
            aVar.u(true);
        }
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
        super.onStart();
        ((h) O()).t(true, false);
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
        super.onStop();
        O().l();
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        O().r(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        a aVarP = P();
        if (getWindow().hasFeature(0)) {
            if (aVarP == null || !aVarP.k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // p089e.i, android.app.Activity
    public final void setContentView(int i10) {
        Q();
        O().o(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        super.setTheme(i10);
        ((h) O()).f61613w0 = i10;
    }

    @Override // p089e.i, android.app.Activity
    public void setContentView(View view) {
        Q();
        O().p(view);
    }

    @Override // p089e.i, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Q();
        O().q(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    public void g(b bVar) {
    }

    public void p(b bVar) {
    }
}
