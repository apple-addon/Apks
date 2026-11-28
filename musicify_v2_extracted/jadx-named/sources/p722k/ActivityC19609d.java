package p722k;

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
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.google.android.exoplayer2.offline.RunnableC16400a;
import java.lang.ref.WeakReference;
import p067D1.C0767v;
import p106Ei.C1118N;
import p108F.C1226u;
import p204Jc.C2859a;
import p457W.C7296K;
import p725k2.C19645e;
import p725k2.C19649i;
import p725k2.C19664x;
import p784o.AbstractC20923b;
import p784o.C20925d;
import p784o.C20928g;
import p821q.C21686N;
import p821q.C21703c0;
import p821q.C21712j;
import p843r2.C22905f;

/* JADX INFO: renamed from: k.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC19609d extends ActivityC9033t implements InterfaceC19610e {

    /* JADX INFO: renamed from: c0 */
    public LayoutInflaterFactory2C19613h f63148c0;

    public ActivityC19609d() {
        this.f58519d.f63481b.m26260c("androidx:appcompat", new C19607b(this));
        m24213J(new C19608c(this));
    }

    /* JADX INFO: renamed from: O */
    public final AbstractC19611f m26101O() {
        if (this.f63148c0 == null) {
            AbstractC19611f.c cVar = AbstractC19611f.f63149a;
            this.f63148c0 = new LayoutInflaterFactory2C19613h(this, null, this, this);
        }
        return this.f63148c0;
    }

    /* JADX INFO: renamed from: P */
    public final AbstractC19606a m26102P() {
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        layoutInflaterFactory2C19613h.m26133G();
        return layoutInflaterFactory2C19613h.f63178L;
    }

    /* JADX INFO: renamed from: Q */
    public final void m26103Q() {
        C2859a.m4707e(getWindow().getDecorView(), this);
        C0767v.m1399k(getWindow().getDecorView(), this);
        C7296K.m9765h(getWindow().getDecorView(), this);
        C1118N.m1835h(getWindow().getDecorView(), this);
    }

    /* JADX INFO: renamed from: R */
    public boolean mo15791R() {
        Intent intentM26217b = C19649i.m26217b(this);
        if (intentM26217b == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentM26217b)) {
            mo15962H(intentM26217b);
            return true;
        }
        C19664x c19664x = new C19664x(this);
        Intent intentM26217b2 = C19649i.m26217b(this);
        if (intentM26217b2 == null) {
            intentM26217b2 = C19649i.m26217b(this);
        }
        if (intentM26217b2 != null) {
            ComponentName component = intentM26217b2.getComponent();
            if (component == null) {
                component = intentM26217b2.resolveActivity(c19664x.f63442b.getPackageManager());
            }
            c19664x.m26246e(component);
            c19664x.f63441a.add(intentM26217b2);
        }
        c19664x.m26247f();
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26103Q();
        m26101O().mo26106c(view, layoutParams);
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
        C20925d c20925d;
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
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        layoutInflaterFactory2C19613h.f63207r0 = true;
        int i50 = layoutInflaterFactory2C19613h.f63211v0;
        if (i50 == -100) {
            i50 = AbstractC19611f.f63150b;
        }
        int iM26135I = layoutInflaterFactory2C19613h.m26135I(context, i50);
        if (AbstractC19611f.m26104i(context) && AbstractC19611f.m26104i(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AbstractC19611f.f63157j) {
                    try {
                        C22905f c22905f = AbstractC19611f.f63151c;
                        if (c22905f == null) {
                            if (AbstractC19611f.f63152d == null) {
                                AbstractC19611f.f63152d = C22905f.m29232a(C19645e.m26213b(context));
                            }
                            if (!AbstractC19611f.f63152d.f76387a.f76389a.isEmpty()) {
                                AbstractC19611f.f63151c = AbstractC19611f.f63152d;
                            }
                        } else if (!c22905f.equals(AbstractC19611f.f63152d)) {
                            C22905f c22905f2 = AbstractC19611f.f63151c;
                            AbstractC19611f.f63152d = c22905f2;
                            C19645e.m26212a(context, c22905f2.f76387a.f76389a.toLanguageTags());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else if (!AbstractC19611f.f63154f) {
                AbstractC19611f.f63149a.execute(new RunnableC16400a(context, 1));
            }
        }
        C22905f c22905fM26125v = LayoutInflaterFactory2C19613h.m26125v(context);
        Configuration configuration3 = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C19613h.m26126z(context, iM26135I, c22905fM26125v, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof C20925d) {
                    try {
                        ((C20925d) context).m27504a(LayoutInflaterFactory2C19613h.m26126z(context, iM26135I, c22905fM26125v, null, false));
                    } catch (IllegalStateException unused2) {
                        if (LayoutInflaterFactory2C19613h.f63166M0) {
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
                                    LayoutInflaterFactory2C19613h.f.m26149a(configuration, configuration2, configuration3);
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
                            Configuration configurationM26126z = LayoutInflaterFactory2C19613h.m26126z(context, iM26135I, c22905fM26125v, configuration3, true);
                            c20925d = new C20925d(context, R.style.Theme_AppCompat_Empty);
                            c20925d.m27504a(configurationM26126z);
                            try {
                                if (context.getTheme() != null) {
                                    c20925d.getTheme().rebase();
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = c20925d;
                        }
                    }
                } else if (LayoutInflaterFactory2C19613h.f63166M0) {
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
                            LayoutInflaterFactory2C19613h.f.m26149a(configuration, configuration2, configuration3);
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
                    Configuration configurationM26126z2 = LayoutInflaterFactory2C19613h.m26126z(context, iM26135I, c22905fM26125v, configuration3, true);
                    c20925d = new C20925d(context, R.style.Theme_AppCompat_Empty);
                    c20925d.m27504a(configurationM26126z2);
                    if (context.getTheme() != null) {
                        c20925d.getTheme().rebase();
                    }
                    context = c20925d;
                }
            }
        } else if (context instanceof C20925d) {
            ((C20925d) context).m27504a(LayoutInflaterFactory2C19613h.m26126z(context, iM26135I, c22905fM26125v, null, false));
        } else if (LayoutInflaterFactory2C19613h.f63166M0) {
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
                    LayoutInflaterFactory2C19613h.f.m26149a(configuration, configuration2, configuration3);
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
            Configuration configurationM26126z3 = LayoutInflaterFactory2C19613h.m26126z(context, iM26135I, c22905fM26125v, configuration3, true);
            c20925d = new C20925d(context, R.style.Theme_AppCompat_Empty);
            c20925d.m27504a(configurationM26126z3);
            if (context.getTheme() != null) {
                c20925d.getTheme().rebase();
            }
            context = c20925d;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (getWindow().hasFeature(0)) {
            if (abstractC19606aM26102P == null || !abstractC19606aM26102P.mo26071a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // p725k2.ActivityC19646f, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (keyCode == 82 && abstractC19606aM26102P != null && abstractC19606aM26102P.mo26080j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final <T extends View> T findViewById(int i10) {
        return (T) m26101O().mo26108e(i10);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        if (layoutInflaterFactory2C19613h.f63179M == null) {
            layoutInflaterFactory2C19613h.m26133G();
            AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
            layoutInflaterFactory2C19613h.f63179M = new C20928g(abstractC19606a != null ? abstractC19606a.mo26075e() : layoutInflaterFactory2C19613h.f63200l);
        }
        return layoutInflaterFactory2C19613h.f63179M;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i10 = C21703c0.f70503a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        m26101O().mo26111h();
    }

    @Override // p609e.ActivityC18198i, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        if (layoutInflaterFactory2C19613h.f63196i0 && layoutInflaterFactory2C19613h.f63190c0) {
            layoutInflaterFactory2C19613h.m26133G();
            AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
            if (abstractC19606a != null) {
                abstractC19606a.mo26077g();
            }
        }
        C21712j c21712jM28406a = C21712j.m28406a();
        Context context = layoutInflaterFactory2C19613h.f63200l;
        synchronized (c21712jM28406a) {
            C21686N c21686n = c21712jM28406a.f70535a;
            synchronized (c21686n) {
                C1226u<WeakReference<Drawable.ConstantState>> c1226u = c21686n.f70437b.get(context);
                if (c1226u != null) {
                    c1226u.m2124a();
                }
            }
        }
        layoutInflaterFactory2C19613h.f63210u0 = new Configuration(layoutInflaterFactory2C19613h.f63200l.getResources().getConfiguration());
        layoutInflaterFactory2C19613h.m26142t(false, false);
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m26101O().mo26113k();
    }

    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (menuItem.getItemId() != 16908332 || abstractC19606aM26102P == null || (abstractC19606aM26102P.mo26074d() & 4) == 0) {
            return false;
        }
        return mo15791R();
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C19613h) m26101O()).m26129C();
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        layoutInflaterFactory2C19613h.m26133G();
        AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
        if (abstractC19606a != null) {
            abstractC19606a.mo26091u(true);
        }
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStart() {
        super.onStart();
        ((LayoutInflaterFactory2C19613h) m26101O()).m26142t(true, false);
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStop() {
        super.onStop();
        m26101O().mo26114l();
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        m26101O().mo26119r(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (getWindow().hasFeature(0)) {
            if (abstractC19606aM26102P == null || !abstractC19606aM26102P.mo26081k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public final void setContentView(int i10) {
        m26103Q();
        m26101O().mo26116o(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        super.setTheme(i10);
        ((LayoutInflaterFactory2C19613h) m26101O()).f63212w0 = i10;
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public void setContentView(View view) {
        m26103Q();
        m26101O().mo26117p(view);
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26103Q();
        m26101O().mo26118q(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    /* JADX INFO: renamed from: g */
    public void mo15813g(AbstractC20923b abstractC20923b) {
    }

    /* JADX INFO: renamed from: p */
    public void mo15816p(AbstractC20923b abstractC20923b) {
    }
}
