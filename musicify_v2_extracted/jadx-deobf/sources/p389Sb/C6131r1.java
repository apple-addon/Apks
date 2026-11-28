package p389Sb;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import com.apple.android.music.common.activity.ChoosePictureActivity;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15572l0;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p196J4.C2663Z;
import p661h.AbstractC18834c;
import p661h.C18842k;
import p661h.InterfaceC18833b;
import p681i.C19023c;
import p681i.C19026f;
import p681i.C19028h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6131r1 implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComponentCallbacksC9028o f20683a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<AbstractC18834c<C18842k>> f20684b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F<AbstractC18834c<Intent>> f20685c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<AbstractC18834c<Uri>> f20686d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f20687e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f20688f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<Uri, Unit> f20689g;

    /* JADX WARN: Multi-variable type inference failed */
    public C6131r1(ComponentCallbacksC9028o componentCallbacksC9028o, C19964F<AbstractC18834c<C18842k>> c19964f, C19964F<AbstractC18834c<Intent>> c19964f2, C19964F<AbstractC18834c<Uri>> c19964f3, String str, String str2, InterfaceC21233l<? super Uri, Unit> interfaceC21233l) {
        this.f20683a = componentCallbacksC9028o;
        this.f20684b = c19964f;
        this.f20685c = c19964f2;
        this.f20686d = c19964f3;
        this.f20687e = str;
        this.f20688f = str2;
        this.f20689g = interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [T, h.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, h.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, h.c, java.lang.Object] */
    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onCreate(InterfaceC9131C owner) {
        C19981l.m26525g(owner, "owner");
        C19023c c19023c = new C19023c();
        final ComponentCallbacksC9028o componentCallbacksC9028o = this.f20683a;
        final String str = this.f20687e;
        final C19964F<AbstractC18834c<Intent>> c19964f = this.f20685c;
        final String str2 = this.f20688f;
        ?? RegisterForActivityResult = componentCallbacksC9028o.registerForActivityResult(c19023c, new InterfaceC18833b() { // from class: Sb.o1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p661h.InterfaceC18833b
            /* JADX INFO: renamed from: c */
            public final void mo1509c(Object obj) {
                Uri uri = (Uri) obj;
                Objects.toString(uri);
                if (uri != null) {
                    ComponentCallbacksC9028o componentCallbacksC9028o2 = componentCallbacksC9028o;
                    Uri uriM19463c = C15572l0.m19463c(componentCallbacksC9028o2.getContext(), uri, str);
                    Intent intent = new Intent(componentCallbacksC9028o2.getContext(), (Class<?>) ChoosePictureActivity.class);
                    intent.putExtra("Mode", 2);
                    String str3 = str2;
                    if (str3 != null) {
                        intent.putExtra("titleOfPage", str3);
                    }
                    intent.putExtra("Image", uriM19463c.toString());
                    AbstractC18834c abstractC18834c = (AbstractC18834c) c19964f.f64587a;
                    if (abstractC18834c != null) {
                        abstractC18834c.mo12333a(intent, null);
                    }
                }
            }
        });
        C19981l.m26524f(RegisterForActivityResult, "registerForActivityResult(...)");
        this.f20684b.f64587a = RegisterForActivityResult;
        ?? RegisterForActivityResult2 = componentCallbacksC9028o.registerForActivityResult(new C19026f(), new C2663Z(this.f20689g, 2));
        C19981l.m26524f(RegisterForActivityResult2, "registerForActivityResult(...)");
        c19964f.f64587a = RegisterForActivityResult2;
        ?? RegisterForActivityResult3 = componentCallbacksC9028o.registerForActivityResult(new C19028h(), new InterfaceC18833b() { // from class: Sb.p1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p661h.InterfaceC18833b
            /* JADX INFO: renamed from: c */
            public final void mo1509c(Object obj) {
                Uri uriM11633d;
                Boolean success = (Boolean) obj;
                C19981l.m26525g(success, "success");
                if (success.booleanValue()) {
                    C15564i c15564i = C15564i.f52666a;
                    ComponentCallbacksC9028o componentCallbacksC9028o2 = componentCallbacksC9028o;
                    Context contextRequireContext = componentCallbacksC9028o2.requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    c15564i.getClass();
                    try {
                        File file = new File(contextRequireContext.getExternalFilesDir(null), "image_name");
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        uriM11633d = FileProvider.m11633d(contextRequireContext, file, contextRequireContext.getApplicationContext().getPackageName() + ".provider");
                    } catch (IOException unused) {
                        uriM11633d = null;
                    }
                    if (uriM11633d != null) {
                        Uri uriM19463c = C15572l0.m19463c(componentCallbacksC9028o2.getContext(), uriM11633d, "image_name");
                        Intent intent = new Intent(componentCallbacksC9028o2.getContext(), (Class<?>) ChoosePictureActivity.class);
                        intent.putExtra("Mode", 2);
                        String str3 = str2;
                        if (str3 != null) {
                            intent.putExtra("titleOfPage", str3);
                        }
                        intent.putExtra("Image", uriM19463c.toString());
                        AbstractC18834c abstractC18834c = (AbstractC18834c) c19964f.f64587a;
                        if (abstractC18834c != null) {
                            abstractC18834c.mo12333a(intent, null);
                        }
                    }
                }
            }
        });
        C19981l.m26524f(RegisterForActivityResult3, "registerForActivityResult(...)");
        this.f20686d.f64587a = RegisterForActivityResult3;
        componentCallbacksC9028o.getLifecycle().mo12772d(this);
    }
}
