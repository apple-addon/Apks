package p725k2;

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

/* JADX INFO: renamed from: k2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19656p {

    /* JADX INFO: renamed from: a */
    public final Notification.Builder f63412a;

    /* JADX INFO: renamed from: b */
    public final C19653m f63413b;

    /* JADX INFO: renamed from: c */
    public final Bundle f63414c;

    /* JADX INFO: renamed from: k2.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m26238a(Notification.Action.Builder builder) {
            builder.setAuthenticationRequired(false);
        }

        /* JADX INFO: renamed from: b */
        public static void m26239b(Notification.Builder builder, int i10) {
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
    public C19656p(C19653m c19653m) {
        int i10;
        ?? r15;
        int i11;
        new ArrayList();
        this.f63414c = new Bundle();
        this.f63413b = c19653m;
        Notification.Builder builder = new Notification.Builder(c19653m.f63387a, c19653m.f63406t);
        this.f63412a = builder;
        Notification notification = c19653m.f63409w;
        Resources resources = null;
        int i12 = 2;
        int i13 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c19653m.f63391e).setContentText(c19653m.f63392f).setContentInfo(null).setContentIntent(c19653m.f63393g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(c19653m.f63395i).setProgress(0, 0, false);
        IconCompat iconCompat = c19653m.f63394h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.m11646i());
        builder.setSubText(null).setUsesChronometer(c19653m.f63398l).setPriority(c19653m.f63396j);
        AbstractC19655o abstractC19655o = c19653m.f63399m;
        if (abstractC19655o instanceof C19654n) {
            C19654n c19654n = (C19654n) abstractC19655o;
            int color = c19654n.f63411a.f63387a.getColor(R.color.call_notification_decline_color);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) c19654n.f63411a.f63387a.getResources().getString(R.string.call_notification_hang_up_action));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, spannableStringBuilder.length(), 18);
            C19650j c19650jM26219a = new C19650j.a(IconCompat.m11639b(c19654n.f63411a.f63387a, R.drawable.ic_call_decline), spannableStringBuilder, null, new Bundle()).m26219a();
            c19650jM26219a.f63368a.putBoolean("key_action_priority", true);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(c19650jM26219a);
            ArrayList<C19650j> arrayList2 = c19654n.f63411a.f63388b;
            if (arrayList2 != null) {
                for (C19650j c19650j : arrayList2) {
                    c19650j.getClass();
                    if (!c19650j.f63368a.getBoolean("key_action_priority") && i12 > 1) {
                        arrayList.add(c19650j);
                        i12--;
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m26237a((C19650j) it.next());
            }
        } else {
            Iterator<C19650j> it2 = c19653m.f63388b.iterator();
            while (it2.hasNext()) {
                m26237a(it2.next());
            }
        }
        Bundle bundle = c19653m.f63403q;
        if (bundle != null) {
            this.f63414c.putAll(bundle);
        }
        this.f63412a.setShowWhen(c19653m.f63397k);
        this.f63412a.setLocalOnly(c19653m.f63402p);
        this.f63412a.setGroup(c19653m.f63400n);
        this.f63412a.setSortKey(null);
        this.f63412a.setGroupSummary(c19653m.f63401o);
        this.f63412a.setCategory(null);
        this.f63412a.setColor(c19653m.f63404r);
        this.f63412a.setVisibility(c19653m.f63405s);
        this.f63412a.setPublicVersion(null);
        this.f63412a.setSound(notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList3 = c19653m.f63410x;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator<String> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                this.f63412a.addPerson(it3.next());
            }
        }
        ArrayList<C19650j> arrayList4 = c19653m.f63390d;
        if (arrayList4.size() > 0) {
            if (c19653m.f63403q == null) {
                c19653m.f63403q = new Bundle();
            }
            Bundle bundle2 = c19653m.f63403q.getBundle("android.car.EXTENSIONS");
            ?? bundle3 = bundle2 == null ? new Bundle() : bundle2;
            ?? bundle4 = new Bundle((Bundle) bundle3);
            ?? bundle5 = new Bundle();
            int i14 = 0;
            while (i14 < arrayList4.size()) {
                String string = Integer.toString(i14);
                C19650j c19650j2 = arrayList4.get(i14);
                ?? bundle6 = new Bundle();
                if (c19650j2.f63369b == null && (i11 = c19650j2.f63373f) != 0) {
                    c19650j2.f63369b = IconCompat.m11640c(resources, "", i11);
                }
                IconCompat iconCompat2 = c19650j2.f63369b;
                bundle6.putInt("icon", iconCompat2 != null ? iconCompat2.m11641d() : i13);
                bundle6.putCharSequence("title", c19650j2.f63374g);
                bundle6.putParcelable("actionIntent", c19650j2.f63375h);
                Bundle bundle7 = c19650j2.f63368a;
                Bundle bundle8 = bundle7 != null ? new Bundle(bundle7) : new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", c19650j2.f63371d);
                bundle6.putBundle("extras", bundle8);
                C19662v[] c19662vArr = c19650j2.f63370c;
                if (c19662vArr == null) {
                    r15 = resources;
                } else {
                    r15 = new Bundle[c19662vArr.length];
                    while (i13 < c19662vArr.length) {
                        C19662v c19662v = c19662vArr[i13];
                        ArrayList<C19650j> arrayList5 = arrayList4;
                        Bundle bundle9 = new Bundle();
                        c19662v.getClass();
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
                ArrayList<C19650j> arrayList6 = arrayList4;
                int i16 = i14;
                bundle6.putParcelableArray("remoteInputs", r15);
                bundle6.putBoolean("showsUserInterface", c19650j2.f63372e);
                bundle6.putInt("semanticAction", 0);
                bundle5.putBundle(string, bundle6);
                i14 = i16 + 1;
                arrayList4 = arrayList6;
                resources = null;
                i13 = 0;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (c19653m.f63403q == null) {
                c19653m.f63403q = new Bundle();
            }
            c19653m.f63403q.putBundle("android.car.EXTENSIONS", bundle3);
            this.f63414c.putBundle("android.car.EXTENSIONS", bundle4);
        }
        this.f63412a.setExtras(c19653m.f63403q);
        this.f63412a.setRemoteInputHistory(null);
        this.f63412a.setBadgeIconType(0);
        this.f63412a.setSettingsText(null);
        this.f63412a.setShortcutId(null);
        this.f63412a.setTimeoutAfter(0L);
        this.f63412a.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(c19653m.f63406t)) {
            this.f63412a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        for (C19660t c19660t : c19653m.f63389c) {
            Notification.Builder builder2 = this.f63412a;
            c19660t.getClass();
            Person.Builder name = new Person.Builder().setName(c19660t.f63434a);
            IconCompat iconCompat3 = c19660t.f63435b;
            builder2.addPerson(name.setIcon(iconCompat3 != null ? iconCompat3.m11646i() : null).setUri(c19660t.f63436c).setKey(c19660t.f63437d).setBot(c19660t.f63438e).setImportant(c19660t.f63439f).build());
        }
        int i17 = Build.VERSION.SDK_INT;
        this.f63412a.setAllowSystemGeneratedContextualActions(c19653m.f63408v);
        this.f63412a.setBubbleMetadata(null);
        if (i17 < 31 || (i10 = c19653m.f63407u) == 0) {
            return;
        }
        a.m26239b(this.f63412a, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m26237a(C19650j c19650j) {
        int i10;
        if (c19650j.f63369b == null && (i10 = c19650j.f63373f) != 0) {
            c19650j.f63369b = IconCompat.m11640c(null, "", i10);
        }
        IconCompat iconCompat = c19650j.f63369b;
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompat != null ? iconCompat.m11646i() : null, c19650j.f63374g, c19650j.f63375h);
        C19662v[] c19662vArr = c19650j.f63370c;
        if (c19662vArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[c19662vArr.length];
            for (int i11 = 0; i11 < c19662vArr.length; i11++) {
                c19662vArr[i11].getClass();
                RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(null).setLabel(null).setChoices(null).setAllowFreeFormInput(false).addExtras(null);
                builderAddExtras.setEditChoicesBeforeSending(0);
                remoteInputArr[i11] = builderAddExtras.build();
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = c19650j.f63368a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z10 = c19650j.f63371d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z10);
        int i12 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(z10);
        bundle2.putInt("android.support.action.semanticAction", 0);
        builder.setSemanticAction(0);
        builder.setContextual(false);
        if (i12 >= 31) {
            a.m26238a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", c19650j.f63372e);
        builder.addExtras(bundle2);
        this.f63412a.addAction(builder.build());
    }
}
