package com.apple.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import java.io.File;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$sendFile$2", f = "AppUtil.kt", l = {}, m = "invokeSuspend")
public final class C4157k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f51326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51327b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4157k(Context context, String str, Continuation<? super C4157k> continuation) {
        super(2, continuation);
        this.f51326a = context;
        this.f51327b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4157k(this.f51326a, this.f51327b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Object> continuation) {
        return ((C4157k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setSelector(intent);
        intent2.addFlags(1);
        intent2.putExtra("android.intent.extra.EMAIL", new String[]{"applemusic-android-beta@group.apple.com"});
        Context context = this.f51326a;
        intent2.putExtra("android.intent.extra.SUBJECT", context.getResources().getString(R.string.report_email_subject));
        intent2.putExtra("android.intent.extra.TEXT", context.getResources().getString(R.string.report_email_message));
        String str = this.f51327b;
        if (str == null || str.length() == 0) {
            return new Integer(Log.e(C4153i.f51286b, "zipFilePath is empty."));
        }
        Uri uriD = FileProvider.d(context, new File(str), "com.apple.android.music.provider");
        String str2 = C4153i.f51286b;
        Objects.toString(uriD);
        intent2.putExtra("android.intent.extra.STREAM", uriD);
        if (intent2.resolveActivity(context.getPackageManager()) == null) {
            return new Integer(Log.e(str2, "Can't resolve package manager"));
        }
        ((BaseActivity) context).startActivityForResult(intent2, 33);
        return Unit.f62964a;
    }
}
