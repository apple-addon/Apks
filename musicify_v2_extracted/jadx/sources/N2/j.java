package N2;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f12677a = new LinkedHashSet();

    public static M2.b a(Context context, String str) {
        LinkedHashSet keysToMigrate = f12677a;
        l.g(context, "context");
        l.g(keysToMigrate, "keysToMigrate");
        i iVar = new i(keysToMigrate, null);
        h hVar = new h(3, null);
        LinkedHashSet keysToMigrate2 = M2.c.f11975a;
        l.g(context, "context");
        l.g(keysToMigrate2, "keysToMigrate");
        return new M2.b(new M2.a(context, str), keysToMigrate2, iVar, hVar, context, str);
    }
}
