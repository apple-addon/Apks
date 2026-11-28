package p784o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.apple.android.music.R;

/* JADX INFO: renamed from: o.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20925d extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    public static Configuration f67908f;

    /* JADX INFO: renamed from: a */
    public int f67909a;

    /* JADX INFO: renamed from: b */
    public Resources.Theme f67910b;

    /* JADX INFO: renamed from: c */
    public LayoutInflater f67911c;

    /* JADX INFO: renamed from: d */
    public Configuration f67912d;

    /* JADX INFO: renamed from: e */
    public Resources f67913e;

    public C20925d() {
        super(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m27504a(Configuration configuration) {
        if (this.f67913e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f67912d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f67912d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m27505b() {
        if (this.f67910b == null) {
            this.f67910b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f67910b.setTo(theme);
            }
        }
        this.f67910b.applyStyle(this.f67909a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f67913e == null) {
            Configuration configuration = this.f67912d;
            if (configuration == null) {
                this.f67913e = super.getResources();
            } else {
                if (f67908f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f67908f = configuration2;
                }
                if (configuration.equals(f67908f)) {
                    this.f67913e = super.getResources();
                } else {
                    this.f67913e = createConfigurationContext(this.f67912d).getResources();
                }
            }
        }
        return this.f67913e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f67911c == null) {
            this.f67911c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f67911c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f67910b;
        if (theme != null) {
            return theme;
        }
        if (this.f67909a == 0) {
            this.f67909a = R.style.Theme_AppCompat_Light;
        }
        m27505b();
        return this.f67910b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        if (this.f67909a != i10) {
            this.f67909a = i10;
            m27505b();
        }
    }

    public C20925d(Context context, int i10) {
        super(context);
        this.f67909a = i10;
    }
}
