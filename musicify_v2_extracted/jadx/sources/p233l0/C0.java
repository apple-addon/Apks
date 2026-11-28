package p233l0;

import Ck.D;
import Dc.a;
import E1.C1057p;
import E1.C1058q;
import E1.InterfaceC1051j;
import E1.L;
import I.h1;
import I.l1;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p020ai.m;
import p024b0.U0;
import p308oi.l;
import p311p0.p0;
import p312p1.P0;
import p312p1.p1;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f63011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5306t0 f63012b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public U0 f63015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p0 f63016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p1 f63017g;
    public Rect l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C5318z0 f63022m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l<? super List<? extends InterfaceC1051j>, Unit> f63013c = new h1(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l<? super C1057p, Unit> f63014d = new a(9);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L f63018h = new L(4, W.f86327b, "");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C1058q f63019i = C1058q.f3147g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f63020j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f63021k = p020ai.l.a(m.NONE, new D(this, 5));

    public C0(View view, C5270b.a.C0749b c0749b, C5306t0 c5306t0) {
        this.f63011a = view;
        this.f63012b = c5306t0;
        this.f63022m = new C5318z0(c0749b, c5306t0);
    }

    @Override // p312p1.P0
    public final InputConnection a(EditorInfo editorInfo) {
        L l = this.f63018h;
        G.a(editorInfo, l.f3071a.f86347b, l.f3072b, this.f63019i, null);
        B0.a aVar = B0.f63004a;
        if (c.d()) {
            c.a().i(editorInfo);
        }
        F0 f10 = new F0(this.f63018h, new l1(this), this.f63019i.f3150c, this.f63015e, this.f63016f, this.f63017g);
        this.f63020j.add(new WeakReference(f10));
        return f10;
    }
}
