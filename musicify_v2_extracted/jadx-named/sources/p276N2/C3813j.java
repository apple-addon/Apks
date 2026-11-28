package p276N2;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p255M2.C3595a;
import p255M2.C3596b;
import p255M2.C3597c;

/* JADX INFO: renamed from: N2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3813j {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f12831a = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public static C3596b m5809a(Context context, String str) {
        LinkedHashSet keysToMigrate = f12831a;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(keysToMigrate, "keysToMigrate");
        C3812i c3812i = new C3812i(keysToMigrate, null);
        C3811h c3811h = new C3811h(3, null);
        LinkedHashSet keysToMigrate2 = C3597c.f12116a;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(keysToMigrate2, "keysToMigrate");
        return new C3596b(new C3595a(context, str), keysToMigrate2, c3812i, c3811h, context, str);
    }
}
