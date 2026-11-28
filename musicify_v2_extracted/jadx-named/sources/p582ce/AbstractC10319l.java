package p582ce;

import android.content.Context;
import ne.C20856m;

/* JADX INFO: renamed from: ce.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10319l {

    /* JADX INFO: renamed from: a */
    public final Context f37856a;

    /* JADX INFO: renamed from: b */
    public final String f37857b;

    /* JADX INFO: renamed from: c */
    public final BinderC10296L f37858c = new BinderC10296L(this);

    public AbstractC10319l(Context context, String str) {
        this.f37856a = context.getApplicationContext();
        C20856m.m27424e(str);
        this.f37857b = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract C10312e mo14807a(String str);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo14808b();
}
