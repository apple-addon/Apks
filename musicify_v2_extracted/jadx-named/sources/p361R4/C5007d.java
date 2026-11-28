package p361R4;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p298O4.C4386s;
import p728k5.C19676b;
import p843r2.C22902c;

/* JADX INFO: renamed from: R4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5007d {

    /* JADX INFO: renamed from: a */
    public final String f17076a;

    /* JADX INFO: renamed from: b */
    public final int f17077b;

    /* JADX INFO: renamed from: c */
    public final Bundle f17078c;

    /* JADX INFO: renamed from: d */
    public final Bundle f17079d;

    public C5007d(C4386s c4386s, int i10) {
        this.f17076a = c4386s.f14913f;
        this.f17077b = i10;
        C5006c c5006c = c4386s.f14915h;
        this.f17078c = c5006c.m7299a();
        Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        this.f17079d = bundleM29230a;
        c5006c.f17069h.m26263b(bundleM29230a);
    }

    public C5007d(Bundle state) {
        C19981l.m26525g(state, "state");
        String string = state.getString("nav-entry-state:id");
        if (string != null) {
            this.f17076a = string;
            this.f17077b = C19676b.m26253a("nav-entry-state:destination-id", state);
            this.f17078c = C19676b.m26254b("nav-entry-state:args", state);
            this.f17079d = C19676b.m26254b("nav-entry-state:saved-state", state);
            return;
        }
        C0236h.m493n("nav-entry-state:id");
        throw null;
    }
}
