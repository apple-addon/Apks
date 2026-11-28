package R4;

import I.C1273x0;
import O4.C1808s;
import O4.G;
import O4.P;
import android.os.Bundle;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.D;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.U;
import androidx.lifecycle.W;
import androidx.lifecycle.b0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1808s f16849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f16850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f16851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC2922u.b f16852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f16853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f16855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p218k5.d f16856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D f16858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AbstractC2922u.b f16859k;
    public final W l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t f16860m;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LR4/c$a;", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/SavedStateHandle;", PersonalSocialProfile.Attribute.HANDLE, "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SavedStateHandle f16861a;

        public a(SavedStateHandle handle) {
            kotlin.jvm.internal.l.g(handle, "handle");
            this.f16861a = handle;
        }
    }

    public c(C1808s entry) {
        kotlin.jvm.internal.l.g(entry, "entry");
        this.f16849a = entry;
        this.f16850b = entry.f14721b;
        this.f16851c = entry.f14722c;
        this.f16852d = entry.f14723d;
        this.f16853e = entry.f14724e;
        this.f16854f = entry.f14725f;
        this.f16855g = entry.f14726g;
        this.f16856h = new p218k5.d(new p256m5.b(entry, new C1273x0(entry, 9)));
        t tVarB = p020ai.l.b(new J0.b(1));
        this.f16858j = new D(entry);
        this.f16859k = AbstractC2922u.b.INITIALIZED;
        this.l = (W) tVarB.getValue();
        this.f16860m = p020ai.l.b(new b(0));
    }

    public final Bundle a() {
        Bundle bundle = this.f16851c;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        bundleA.putAll(bundle);
        return bundleA;
    }

    public final void b() {
        if (!this.f16857i) {
            p218k5.d dVar = this.f16856h;
            dVar.f61876a.a();
            this.f16857i = true;
            if (this.f16853e != null) {
                U.b(this.f16849a);
            }
            dVar.a(this.f16855g);
        }
        int iOrdinal = this.f16852d.ordinal();
        int iOrdinal2 = this.f16859k.ordinal();
        D d10 = this.f16858j;
        if (iOrdinal < iOrdinal2) {
            d10.i(this.f16852d);
        } else {
            d10.i(this.f16859k);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(kotlin.jvm.internal.G.f62970a.b(this.f16849a.getClass()).i());
        sb2.append("(" + this.f16854f + ')');
        sb2.append(" destination=");
        sb2.append(this.f16850b);
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
