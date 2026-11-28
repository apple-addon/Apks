package p740l0;

import ai.C8535l;
import ai.EnumC8536m;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.C8975c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p064Ck.C0656D;
import p078Dc.C0844a;
import p089E1.C0952L;
import p089E1.C0981p;
import p089E1.C0982q;
import p089E1.InterfaceC0975j;
import p170I.C2115h1;
import p170I.C2127l1;
import p558b0.C9641U0;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;
import p808p1.InterfaceC21408P0;
import p808p1.InterfaceC21475p1;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20001C0 implements InterfaceC21408P0 {

    /* JADX INFO: renamed from: a */
    public final View f64630a;

    /* JADX INFO: renamed from: b */
    public final C20102t0 f64631b;

    /* JADX INFO: renamed from: e */
    public C9641U0 f64634e;

    /* JADX INFO: renamed from: f */
    public C21353p0 f64635f;

    /* JADX INFO: renamed from: g */
    public InterfaceC21475p1 f64636g;

    /* JADX INFO: renamed from: l */
    public Rect f64641l;

    /* JADX INFO: renamed from: m */
    public final C20114z0 f64642m;

    /* JADX INFO: renamed from: c */
    public InterfaceC21233l<? super List<? extends InterfaceC0975j>, Unit> f64632c = new C2115h1(5);

    /* JADX INFO: renamed from: d */
    public InterfaceC21233l<? super C0981p, Unit> f64633d = new C0844a(9);

    /* JADX INFO: renamed from: h */
    public C0952L f64637h = new C0952L(4, C25664W.f88245b, "");

    /* JADX INFO: renamed from: i */
    public C0982q f64638i = C0982q.f3152g;

    /* JADX INFO: renamed from: j */
    public final ArrayList f64639j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public final Object f64640k = C8535l.m11030a(EnumC8536m.NONE, new C0656D(this, 5));

    public C20001C0(View view, C20050b.a.b bVar, C20102t0 c20102t0) {
        this.f64630a = view;
        this.f64631b = c20102t0;
        this.f64642m = new C20114z0(bVar, c20102t0);
    }

    @Override // p808p1.InterfaceC21408P0
    /* JADX INFO: renamed from: a */
    public final InputConnection mo26537a(EditorInfo editorInfo) {
        C0952L c0952l = this.f64637h;
        C20008G.m26549a(editorInfo, c0952l.f3074a.f88265b, c0952l.f3075b, this.f64638i, null);
        C19999B0.a aVar = C19999B0.f64623a;
        if (C8975c.m12122d()) {
            C8975c.m12121a().m12129i(editorInfo);
        }
        InputConnectionC20007F0 inputConnectionC20007F0 = new InputConnectionC20007F0(this.f64637h, new C2127l1(this), this.f64638i.f3155c, this.f64634e, this.f64635f, this.f64636g);
        this.f64639j.add(new WeakReference(inputConnectionC20007F0));
        return inputConnectionC20007F0;
    }
}
