package p571c0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import kotlin.Unit;
import p803oi.InterfaceC21240s;
import p985z1.C25664W;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10101a implements InterfaceC21240s {
    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Object mo3070k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        C25664W c25664w = (C25664W) obj5;
        String string = ((CharSequence) obj4).subSequence(C25664W.m31991g(c25664w.f88247a), C25664W.m31990f(c25664w.f88247a)).toString();
        Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType(AppleHeaderName.ContentTypePlainText).putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
        ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
        Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        className.putExtra("android.intent.extra.PROCESS_TEXT", string);
        ((Context) obj).startActivity(className);
        return Unit.f64582a;
    }
}
