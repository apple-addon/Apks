package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p843r2.C22903d;

/* JADX INFO: renamed from: androidx.fragment.app.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9016e implements C22903d.a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f31530a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f31531b;

    public /* synthetic */ C9016e(Object obj, Object obj2) {
        this.f31530a = obj;
        this.f31531b = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Intent intent = (Intent) obj;
        C11931r c11931r = (C11931r) this.f31530a;
        c11931r.getClass();
        Context context = (Context) this.f31531b;
        Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.share_lyrics));
        intentCreateChooser.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            EnumC13331b.m16906M(c11931r.m16067K());
            context.startActivity(intentCreateChooser);
        }
    }

    @Override // p843r2.C22903d.a
    public void onCancel() {
        AbstractC9015d0.b operation = (AbstractC9015d0.b) this.f31531b;
        C19981l.m26525g(operation, "$operation");
        ((Animator) this.f31530a).end();
        if (AbstractC8989G.m12151M(2)) {
            operation.toString();
        }
    }
}
