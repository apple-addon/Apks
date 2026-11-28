package p361R4;

import ai.C8535l;
import ai.C8543t;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9150U;
import androidx.lifecycle.C9152W;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p170I.C2162x0;
import p192J0.C2434b;
import p298O4.C4350G;
import p298O4.C4386s;
import p298O4.InterfaceC4359P;
import p728k5.C19678d;
import p761m5.C20577b;
import p843r2.C22902c;

/* JADX INFO: renamed from: R4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5006c {

    /* JADX INFO: renamed from: a */
    public final C4386s f17062a;

    /* JADX INFO: renamed from: b */
    public final C4350G f17063b;

    /* JADX INFO: renamed from: c */
    public final Bundle f17064c;

    /* JADX INFO: renamed from: d */
    public AbstractC9187u.b f17065d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4359P f17066e;

    /* JADX INFO: renamed from: f */
    public final String f17067f;

    /* JADX INFO: renamed from: g */
    public final Bundle f17068g;

    /* JADX INFO: renamed from: h */
    public final C19678d f17069h;

    /* JADX INFO: renamed from: i */
    public boolean f17070i;

    /* JADX INFO: renamed from: j */
    public final C9134D f17071j;

    /* JADX INFO: renamed from: k */
    public AbstractC9187u.b f17072k;

    /* JADX INFO: renamed from: l */
    public final C9152W f17073l;

    /* JADX INFO: renamed from: m */
    public final C8543t f17074m;

    /* JADX INFO: renamed from: R4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"LR4/c$a;", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/SavedStateHandle;", PersonalSocialProfile.Attribute.HANDLE, "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "navigation-common_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class a extends AbstractC9159b0 {

        /* JADX INFO: renamed from: a */
        public final SavedStateHandle f17075a;

        public a(SavedStateHandle handle) {
            C19981l.m26525g(handle, "handle");
            this.f17075a = handle;
        }
    }

    public C5006c(C4386s entry) {
        C19981l.m26525g(entry, "entry");
        this.f17062a = entry;
        this.f17063b = entry.f14909b;
        this.f17064c = entry.f14910c;
        this.f17065d = entry.f14911d;
        this.f17066e = entry.f14912e;
        this.f17067f = entry.f14913f;
        this.f17068g = entry.f14914g;
        this.f17069h = new C19678d(new C20577b(entry, new C2162x0(entry, 9)));
        C8543t c8543tM11031b = C8535l.m11031b(new C2434b(1));
        this.f17071j = new C9134D(entry);
        this.f17072k = AbstractC9187u.b.INITIALIZED;
        this.f17073l = (C9152W) c8543tM11031b.getValue();
        this.f17074m = C8535l.m11031b(new C5005b(0));
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m7299a() {
        Bundle bundle = this.f17064c;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        bundleM29230a.putAll(bundle);
        return bundleM29230a;
    }

    /* JADX INFO: renamed from: b */
    public final void m7300b() {
        if (!this.f17070i) {
            C19678d c19678d = this.f17069h;
            c19678d.f63480a.m27123a();
            this.f17070i = true;
            if (this.f17066e != null) {
                C9150U.m12798b(this.f17062a);
            }
            c19678d.m26262a(this.f17068g);
        }
        int iOrdinal = this.f17065d.ordinal();
        int iOrdinal2 = this.f17072k.ordinal();
        C9134D c9134d = this.f17071j;
        if (iOrdinal < iOrdinal2) {
            c9134d.m12777i(this.f17065d);
        } else {
            c9134d.m12777i(this.f17072k);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C19965G.f64588a.mo26494b(this.f17062a.getClass()).mo26515i());
        sb2.append("(" + this.f17067f + ')');
        sb2.append(" destination=");
        sb2.append(this.f17063b);
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
