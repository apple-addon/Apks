package Sb;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2910h;
import com.apple.android.music.common.activity.ChoosePictureActivity;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4160l0;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2272r1 implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f20421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<p152h.k>> f20422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<Intent>> f20423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<Uri>> f20424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Uri, Unit> f20427g;

    /* JADX WARN: Multi-variable type inference failed */
    public C2272r1(ComponentCallbacksC2867o componentCallbacksC2867o, kotlin.jvm.internal.F<p152h.c<p152h.k>> f10, kotlin.jvm.internal.F<p152h.c<Intent>> f11, kotlin.jvm.internal.F<p152h.c<Uri>> f12, String str, String str2, p308oi.l<? super Uri, Unit> lVar) {
        this.f20421a = componentCallbacksC2867o;
        this.f20422b = f10;
        this.f20423c = f11;
        this.f20424d = f12;
        this.f20425e = str;
        this.f20426f = str2;
        this.f20427g = lVar;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [T, h.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, h.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, h.c, java.lang.Object] */
    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onCreate(androidx.lifecycle.C owner) {
        kotlin.jvm.internal.l.g(owner, "owner");
        p171i.c cVar = new p171i.c();
        final ComponentCallbacksC2867o componentCallbacksC2867o = this.f20421a;
        final String str = this.f20425e;
        final kotlin.jvm.internal.F<p152h.c<Intent>> f10 = this.f20423c;
        final String str2 = this.f20426f;
        ?? RegisterForActivityResult = componentCallbacksC2867o.registerForActivityResult(cVar, new p152h.b() { // from class: Sb.o1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p152h.b
            public final void c(Object obj) {
                Uri uri = (Uri) obj;
                Objects.toString(uri);
                if (uri != null) {
                    ComponentCallbacksC2867o componentCallbacksC2867o2 = componentCallbacksC2867o;
                    Uri uriC = C4160l0.c(componentCallbacksC2867o2.getContext(), uri, str);
                    Intent intent = new Intent(componentCallbacksC2867o2.getContext(), (Class<?>) ChoosePictureActivity.class);
                    intent.putExtra("Mode", 2);
                    String str3 = str2;
                    if (str3 != null) {
                        intent.putExtra("titleOfPage", str3);
                    }
                    intent.putExtra("Image", uriC.toString());
                    p152h.c cVar2 = (p152h.c) f10.f62969a;
                    if (cVar2 != null) {
                        cVar2.a(intent, null);
                    }
                }
            }
        });
        kotlin.jvm.internal.l.f(RegisterForActivityResult, "registerForActivityResult(...)");
        this.f20422b.f62969a = RegisterForActivityResult;
        ?? RegisterForActivityResult2 = componentCallbacksC2867o.registerForActivityResult(new p171i.f(), new J4.Z(this.f20427g, 2));
        kotlin.jvm.internal.l.f(RegisterForActivityResult2, "registerForActivityResult(...)");
        f10.f62969a = RegisterForActivityResult2;
        ?? RegisterForActivityResult3 = componentCallbacksC2867o.registerForActivityResult(new p171i.h(), new p152h.b() { // from class: Sb.p1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p152h.b
            public final void c(Object obj) {
                Uri uriD;
                Boolean success = (Boolean) obj;
                kotlin.jvm.internal.l.g(success, "success");
                if (success.booleanValue()) {
                    C4153i c4153i = C4153i.f51285a;
                    ComponentCallbacksC2867o componentCallbacksC2867o2 = componentCallbacksC2867o;
                    Context contextRequireContext = componentCallbacksC2867o2.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    c4153i.getClass();
                    try {
                        File file = new File(contextRequireContext.getExternalFilesDir(null), "image_name");
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        uriD = FileProvider.d(contextRequireContext, file, contextRequireContext.getApplicationContext().getPackageName() + ".provider");
                    } catch (IOException unused) {
                        uriD = null;
                    }
                    if (uriD != null) {
                        Uri uriC = C4160l0.c(componentCallbacksC2867o2.getContext(), uriD, "image_name");
                        Intent intent = new Intent(componentCallbacksC2867o2.getContext(), (Class<?>) ChoosePictureActivity.class);
                        intent.putExtra("Mode", 2);
                        String str3 = str2;
                        if (str3 != null) {
                            intent.putExtra("titleOfPage", str3);
                        }
                        intent.putExtra("Image", uriC.toString());
                        p152h.c cVar2 = (p152h.c) f10.f62969a;
                        if (cVar2 != null) {
                            cVar2.a(intent, null);
                        }
                    }
                }
            }
        });
        kotlin.jvm.internal.l.f(RegisterForActivityResult3, "registerForActivityResult(...)");
        this.f20424d.f62969a = RegisterForActivityResult3;
        componentCallbacksC2867o.getLifecycle().d(this);
    }
}
