package com.apple.android.music.utils;

import ai.C8541r;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppUtil$sendFile$2", m24904f = "AppUtil.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15569k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f52708a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52709b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15569k(Context context, String str, Continuation<? super C15569k> continuation) {
        super(2, continuation);
        this.f52708a = context;
        this.f52709b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15569k(this.f52708a, this.f52709b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
        return ((C15569k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setSelector(intent);
        intent2.addFlags(1);
        intent2.putExtra("android.intent.extra.EMAIL", new String[]{"applemusic-android-beta@group.apple.com"});
        Context context = this.f52708a;
        intent2.putExtra("android.intent.extra.SUBJECT", context.getResources().getString(R.string.report_email_subject));
        intent2.putExtra("android.intent.extra.TEXT", context.getResources().getString(R.string.report_email_message));
        String str = this.f52709b;
        if (str == null || str.length() == 0) {
            return new Integer(Log.e(C15564i.f52667b, "zipFilePath is empty."));
        }
        Uri uriM11633d = FileProvider.m11633d(context, new File(str), "com.apple.android.music.provider");
        String str2 = C15564i.f52667b;
        Objects.toString(uriM11633d);
        intent2.putExtra("android.intent.extra.STREAM", uriM11633d);
        if (intent2.resolveActivity(context.getPackageManager()) == null) {
            return new Integer(Log.e(str2, "Can't resolve package manager"));
        }
        ((BaseActivity) context).startActivityForResult(intent2, 33);
        return Unit.f64582a;
    }
}
