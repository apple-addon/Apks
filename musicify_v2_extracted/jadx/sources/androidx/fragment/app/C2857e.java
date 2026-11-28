package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;

/* JADX INFO: renamed from: androidx.fragment.app.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2857e implements r2.d.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f31068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31069b;

    public /* synthetic */ C2857e(Object obj, Object obj2) {
        this.f31068a = obj;
        this.f31069b = obj2;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Intent intent = (Intent) obj;
        com.apple.android.music.common.r rVar = (com.apple.android.music.common.r) this.f31068a;
        rVar.getClass();
        Context context = (Context) this.f31069b;
        Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.share_lyrics));
        intentCreateChooser.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            com.apple.android.music.metrics.b.M(rVar.K());
            context.startActivity(intentCreateChooser);
        }
    }

    @Override // r2.d.a
    public void onCancel() {
        d0.b operation = (d0.b) this.f31069b;
        kotlin.jvm.internal.l.g(operation, "$operation");
        ((Animator) this.f31068a).end();
        if (G.M(2)) {
            operation.toString();
        }
    }
}
