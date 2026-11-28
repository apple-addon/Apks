package p215k2;

import android.app.Notification;
import android.app.Person;
import android.app.RemoteInput;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.core.graphics.drawable.IconCompat;
import com.apple.android.music.R;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Notification.Builder f61808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f61809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f61810c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(Notification.Action.Builder builder) {
            builder.setAuthenticationRequired(false);
        }

        public static void b(Notification.Builder builder, int i10) {
            builder.setForegroundServiceBehavior(i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.os.Bundle[]] */
    /* JADX WARN: Type inference failed for: r15v3, types: [android.os.Parcelable[]] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r2v26, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r3v52, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r5v34, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.os.Bundle] */
    public p(m mVar) {
        int i10;
        ?? r15;
        int i11;
        new ArrayList();
        this.f61810c = new Bundle();
        this.f61809b = mVar;
        Notification.Builder builder = new Notification.Builder(mVar.f61785a, mVar.f61803t);
        this.f61808a = builder;
        Notification notification = mVar.w;
        Resources resources = null;
        int i12 = 2;
        int i13 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(mVar.f61789e).setContentText(mVar.f61790f).setContentInfo(null).setContentIntent(mVar.f61791g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(mVar.f61793i).setProgress(0, 0, false);
        IconCompat iconCompat = mVar.f61792h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.i());
        builder.setSubText(null).setUsesChronometer(mVar.l).setPriority(mVar.f61794j);
        o oVar = mVar.f61796m;
        if (oVar instanceof n) {
            n nVar = (n) oVar;
            int color = nVar.f61807a.f61785a.getColor(R.color.call_notification_decline_color);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) nVar.f61807a.f61785a.getResources().getString(R.string.call_notification_hang_up_action));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, spannableStringBuilder.length(), 18);
            j jVarA = new j.a(IconCompat.b(nVar.f61807a.f61785a, R.drawable.ic_call_decline), spannableStringBuilder, null, new Bundle()).a();
            jVarA.f61766a.putBoolean("key_action_priority", true);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(jVarA);
            ArrayList<j> arrayList2 = nVar.f61807a.f61786b;
            if (arrayList2 != null) {
                for (j jVar : arrayList2) {
                    jVar.getClass();
                    if (!jVar.f61766a.getBoolean("key_action_priority") && i12 > 1) {
                        arrayList.add(jVar);
                        i12--;
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((j) it.next());
            }
        } else {
            Iterator<j> it2 = mVar.f61786b.iterator();
            while (it2.hasNext()) {
                a(it2.next());
            }
        }
        Bundle bundle = mVar.f61800q;
        if (bundle != null) {
            this.f61810c.putAll(bundle);
        }
        this.f61808a.setShowWhen(mVar.f61795k);
        this.f61808a.setLocalOnly(mVar.f61799p);
        this.f61808a.setGroup(mVar.f61797n);
        this.f61808a.setSortKey(null);
        this.f61808a.setGroupSummary(mVar.f61798o);
        this.f61808a.setCategory(null);
        this.f61808a.setColor(mVar.f61801r);
        this.f61808a.setVisibility(mVar.f61802s);
        this.f61808a.setPublicVersion(null);
        this.f61808a.setSound(notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList3 = mVar.f61806x;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator<String> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                this.f61808a.addPerson(it3.next());
            }
        }
        ArrayList<j> arrayList4 = mVar.f61788d;
        if (arrayList4.size() > 0) {
            if (mVar.f61800q == null) {
                mVar.f61800q = new Bundle();
            }
            Bundle bundle2 = mVar.f61800q.getBundle("android.car.EXTENSIONS");
            ?? bundle3 = bundle2 == null ? new Bundle() : bundle2;
            ?? bundle4 = new Bundle((Bundle) bundle3);
            ?? bundle5 = new Bundle();
            int i14 = 0;
            while (i14 < arrayList4.size()) {
                String string = Integer.toString(i14);
                j jVar2 = arrayList4.get(i14);
                ?? bundle6 = new Bundle();
                if (jVar2.f61767b == null && (i11 = jVar2.f61771f) != 0) {
                    jVar2.f61767b = IconCompat.c(resources, "", i11);
                }
                IconCompat iconCompat2 = jVar2.f61767b;
                bundle6.putInt("icon", iconCompat2 != null ? iconCompat2.d() : i13);
                bundle6.putCharSequence("title", jVar2.f61772g);
                bundle6.putParcelable("actionIntent", jVar2.f61773h);
                Bundle bundle7 = jVar2.f61766a;
                Bundle bundle8 = bundle7 != null ? new Bundle(bundle7) : new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", jVar2.f61769d);
                bundle6.putBundle("extras", bundle8);
                v[] vVarArr = jVar2.f61768c;
                if (vVarArr == null) {
                    r15 = resources;
                } else {
                    r15 = new Bundle[vVarArr.length];
                    while (i13 < vVarArr.length) {
                        v vVar = vVarArr[i13];
                        ArrayList<j> arrayList5 = arrayList4;
                        Bundle bundle9 = new Bundle();
                        vVar.getClass();
                        int i15 = i13;
                        bundle9.putString("resultKey", null);
                        bundle9.putCharSequence(Constants.ScionAnalytics.PARAM_LABEL, null);
                        bundle9.putCharSequenceArray("choices", null);
                        bundle9.putBoolean("allowFreeFormInput", false);
                        bundle9.putBundle("extras", null);
                        r15[i15] = bundle9;
                        i13 = i15 + 1;
                        arrayList4 = arrayList5;
                        i14 = i14;
                    }
                }
                ArrayList<j> arrayList6 = arrayList4;
                int i16 = i14;
                bundle6.putParcelableArray("remoteInputs", r15);
                bundle6.putBoolean("showsUserInterface", jVar2.f61770e);
                bundle6.putInt("semanticAction", 0);
                bundle5.putBundle(string, bundle6);
                i14 = i16 + 1;
                arrayList4 = arrayList6;
                resources = null;
                i13 = 0;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (mVar.f61800q == null) {
                mVar.f61800q = new Bundle();
            }
            mVar.f61800q.putBundle("android.car.EXTENSIONS", bundle3);
            this.f61810c.putBundle("android.car.EXTENSIONS", bundle4);
        }
        this.f61808a.setExtras(mVar.f61800q);
        this.f61808a.setRemoteInputHistory(null);
        this.f61808a.setBadgeIconType(0);
        this.f61808a.setSettingsText(null);
        this.f61808a.setShortcutId(null);
        this.f61808a.setTimeoutAfter(0L);
        this.f61808a.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(mVar.f61803t)) {
            this.f61808a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        for (t tVar : mVar.f61787c) {
            Notification.Builder builder2 = this.f61808a;
            tVar.getClass();
            Person.Builder name = new Person.Builder().setName(tVar.f61830a);
            IconCompat iconCompat3 = tVar.f61831b;
            builder2.addPerson(name.setIcon(iconCompat3 != null ? iconCompat3.i() : null).setUri(tVar.f61832c).setKey(tVar.f61833d).setBot(tVar.f61834e).setImportant(tVar.f61835f).build());
        }
        int i17 = Build.VERSION.SDK_INT;
        this.f61808a.setAllowSystemGeneratedContextualActions(mVar.f61805v);
        this.f61808a.setBubbleMetadata(null);
        if (i17 < 31 || (i10 = mVar.f61804u) == 0) {
            return;
        }
        a.b(this.f61808a, i10);
    }

    public final void a(j jVar) {
        int i10;
        if (jVar.f61767b == null && (i10 = jVar.f61771f) != 0) {
            jVar.f61767b = IconCompat.c(null, "", i10);
        }
        IconCompat iconCompat = jVar.f61767b;
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompat != null ? iconCompat.i() : null, jVar.f61772g, jVar.f61773h);
        v[] vVarArr = jVar.f61768c;
        if (vVarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[vVarArr.length];
            for (int i11 = 0; i11 < vVarArr.length; i11++) {
                vVarArr[i11].getClass();
                RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(null).setLabel(null).setChoices(null).setAllowFreeFormInput(false).addExtras(null);
                builderAddExtras.setEditChoicesBeforeSending(0);
                remoteInputArr[i11] = builderAddExtras.build();
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = jVar.f61766a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z10 = jVar.f61769d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z10);
        int i12 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(z10);
        bundle2.putInt("android.support.action.semanticAction", 0);
        builder.setSemanticAction(0);
        builder.setContextual(false);
        if (i12 >= 31) {
            a.a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", jVar.f61770e);
        builder.addExtras(bundle2);
        this.f61808a.addAction(builder.build());
    }
}
