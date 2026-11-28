package p289o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f66245f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f66247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f66248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f66249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f66250e;

    public d() {
        super(null);
    }

    public final void a(Configuration configuration) {
        if (this.f66250e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f66249d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f66249d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f66247b == null) {
            this.f66247b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f66247b.setTo(theme);
            }
        }
        this.f66247b.applyStyle(this.f66246a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f66250e == null) {
            Configuration configuration = this.f66249d;
            if (configuration == null) {
                this.f66250e = super.getResources();
            } else {
                if (f66245f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f66245f = configuration2;
                }
                if (configuration.equals(f66245f)) {
                    this.f66250e = super.getResources();
                } else {
                    this.f66250e = createConfigurationContext(this.f66249d).getResources();
                }
            }
        }
        return this.f66250e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f66248c == null) {
            this.f66248c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f66248c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f66247b;
        if (theme != null) {
            return theme;
        }
        if (this.f66246a == 0) {
            this.f66246a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f66247b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        if (this.f66246a != i10) {
            this.f66246a = i10;
            b();
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f66246a = i10;
    }
}
