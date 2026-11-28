package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.Notification.Builder f61808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p215k2.m f61809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f61810c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.app.Notification.Action.Builder r1) {
                r0 = 0
                r1.setAuthenticationRequired(r0)
                return
        }

        public static void b(android.app.Notification.Builder r0, int r1) {
                r0.setForegroundServiceBehavior(r1)
                return
        }
    }

    public p(p215k2.m r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            r0.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r0.f61810c = r2
            r0.f61809b = r1
            android.content.Context r2 = r1.f61785a
            java.lang.String r3 = r1.f61803t
            android.app.Notification$Builder r4 = new android.app.Notification$Builder
            r4.<init>(r2, r3)
            r0.f61808a = r4
            android.app.Notification r2 = r1.w
            long r5 = r2.when
            android.app.Notification$Builder r3 = r4.setWhen(r5)
            int r5 = r2.icon
            int r6 = r2.iconLevel
            android.app.Notification$Builder r3 = r3.setSmallIcon(r5, r6)
            android.widget.RemoteViews r5 = r2.contentView
            android.app.Notification$Builder r3 = r3.setContent(r5)
            java.lang.CharSequence r5 = r2.tickerText
            r6 = 0
            android.app.Notification$Builder r3 = r3.setTicker(r5, r6)
            long[] r5 = r2.vibrate
            android.app.Notification$Builder r3 = r3.setVibrate(r5)
            int r5 = r2.ledARGB
            int r7 = r2.ledOnMS
            int r8 = r2.ledOffMS
            android.app.Notification$Builder r3 = r3.setLights(r5, r7, r8)
            int r5 = r2.flags
            r7 = 2
            r5 = r5 & r7
            r8 = 0
            r9 = 1
            if (r5 == 0) goto L57
            r5 = r9
            goto L58
        L57:
            r5 = r8
        L58:
            android.app.Notification$Builder r3 = r3.setOngoing(r5)
            int r5 = r2.flags
            r5 = r5 & 8
            if (r5 == 0) goto L64
            r5 = r9
            goto L65
        L64:
            r5 = r8
        L65:
            android.app.Notification$Builder r3 = r3.setOnlyAlertOnce(r5)
            int r5 = r2.flags
            r5 = r5 & 16
            if (r5 == 0) goto L71
            r5 = r9
            goto L72
        L71:
            r5 = r8
        L72:
            android.app.Notification$Builder r3 = r3.setAutoCancel(r5)
            int r5 = r2.defaults
            android.app.Notification$Builder r3 = r3.setDefaults(r5)
            java.lang.CharSequence r5 = r1.f61789e
            android.app.Notification$Builder r3 = r3.setContentTitle(r5)
            java.lang.CharSequence r5 = r1.f61790f
            android.app.Notification$Builder r3 = r3.setContentText(r5)
            android.app.Notification$Builder r3 = r3.setContentInfo(r6)
            android.app.PendingIntent r5 = r1.f61791g
            android.app.Notification$Builder r3 = r3.setContentIntent(r5)
            android.app.PendingIntent r5 = r2.deleteIntent
            android.app.Notification$Builder r3 = r3.setDeleteIntent(r5)
            int r5 = r2.flags
            r5 = r5 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto La0
            r5 = r9
            goto La1
        La0:
            r5 = r8
        La1:
            android.app.Notification$Builder r3 = r3.setFullScreenIntent(r6, r5)
            int r5 = r1.f61793i
            android.app.Notification$Builder r3 = r3.setNumber(r5)
            r3.setProgress(r8, r8, r8)
            androidx.core.graphics.drawable.IconCompat r3 = r1.f61792h
            if (r3 != 0) goto Lb4
            r3 = r6
            goto Lb8
        Lb4:
            android.graphics.drawable.Icon r3 = r3.i()
        Lb8:
            r4.setLargeIcon(r3)
            android.app.Notification$Builder r3 = r4.setSubText(r6)
            boolean r4 = r1.l
            android.app.Notification$Builder r3 = r3.setUsesChronometer(r4)
            int r4 = r1.f61794j
            r3.setPriority(r4)
            k2.o r3 = r1.f61796m
            boolean r4 = r3 instanceof p215k2.n
            if (r4 == 0) goto L169
            k2.n r3 = (p215k2.n) r3
            k2.m r4 = r3.f61807a
            android.content.Context r4 = r4.f61785a
            r5 = 2131099745(0x7f060061, float:1.7811852E38)
            int r4 = r4.getColor(r5)
            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
            r5.<init>()
            k2.m r10 = r3.f61807a
            android.content.Context r10 = r10.f61785a
            android.content.res.Resources r10 = r10.getResources()
            r11 = 2132017809(0x7f140291, float:1.9673907E38)
            java.lang.String r10 = r10.getString(r11)
            r5.append(r10)
            android.text.style.ForegroundColorSpan r10 = new android.text.style.ForegroundColorSpan
            r10.<init>(r4)
            int r4 = r5.length()
            r11 = 18
            r5.setSpan(r10, r8, r4, r11)
            k2.j$a r4 = new k2.j$a
            k2.m r10 = r3.f61807a
            android.content.Context r10 = r10.f61785a
            r11 = 2131231979(0x7f0804eb, float:1.8080054E38)
            androidx.core.graphics.drawable.IconCompat r10 = androidx.core.graphics.drawable.IconCompat.b(r10, r11)
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            r4.<init>(r10, r5, r6, r11)
            k2.j r4 = r4.a()
            android.os.Bundle r5 = r4.f61766a
            java.lang.String r10 = "key_action_priority"
            r5.putBoolean(r10, r9)
            java.util.ArrayList r5 = new java.util.ArrayList
            r11 = 3
            r5.<init>(r11)
            r5.add(r4)
            k2.m r3 = r3.f61807a
            java.util.ArrayList<k2.j> r3 = r3.f61786b
            if (r3 == 0) goto L155
            java.util.Iterator r3 = r3.iterator()
        L135:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L155
            java.lang.Object r4 = r3.next()
            k2.j r4 = (p215k2.j) r4
            r4.getClass()
            android.os.Bundle r11 = r4.f61766a
            boolean r11 = r11.getBoolean(r10)
            if (r11 == 0) goto L14d
            goto L135
        L14d:
            if (r7 <= r9) goto L135
            r5.add(r4)
            int r7 = r7 + (-1)
            goto L135
        L155:
            java.util.Iterator r3 = r5.iterator()
        L159:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L17f
            java.lang.Object r4 = r3.next()
            k2.j r4 = (p215k2.j) r4
            r0.a(r4)
            goto L159
        L169:
            java.util.ArrayList<k2.j> r3 = r1.f61786b
            java.util.Iterator r3 = r3.iterator()
        L16f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L17f
            java.lang.Object r4 = r3.next()
            k2.j r4 = (p215k2.j) r4
            r0.a(r4)
            goto L16f
        L17f:
            android.os.Bundle r3 = r1.f61800q
            if (r3 == 0) goto L188
            android.os.Bundle r4 = r0.f61810c
            r4.putAll(r3)
        L188:
            android.app.Notification$Builder r3 = r0.f61808a
            boolean r4 = r1.f61795k
            r3.setShowWhen(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            boolean r4 = r1.f61799p
            r3.setLocalOnly(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            java.lang.String r4 = r1.f61797n
            r3.setGroup(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            r3.setSortKey(r6)
            android.app.Notification$Builder r3 = r0.f61808a
            boolean r4 = r1.f61798o
            r3.setGroupSummary(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            r3.setCategory(r6)
            android.app.Notification$Builder r3 = r0.f61808a
            int r4 = r1.f61801r
            r3.setColor(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            int r4 = r1.f61802s
            r3.setVisibility(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            r3.setPublicVersion(r6)
            android.app.Notification$Builder r3 = r0.f61808a
            android.net.Uri r4 = r2.sound
            android.media.AudioAttributes r2 = r2.audioAttributes
            r3.setSound(r4, r2)
            java.util.ArrayList<java.lang.String> r2 = r1.f61806x
            if (r2 == 0) goto L1ea
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L1ea
            java.util.Iterator r2 = r2.iterator()
        L1d8:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1ea
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            android.app.Notification$Builder r4 = r0.f61808a
            r4.addPerson(r3)
            goto L1d8
        L1ea:
            java.util.ArrayList<k2.j> r2 = r1.f61788d
            int r3 = r2.size()
            if (r3 <= 0) goto L2f0
            android.os.Bundle r3 = r1.f61800q
            if (r3 != 0) goto L1fd
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r1.f61800q = r3
        L1fd:
            android.os.Bundle r3 = r1.f61800q
            java.lang.String r4 = "android.car.EXTENSIONS"
            android.os.Bundle r3 = r3.getBundle(r4)
            if (r3 != 0) goto L20c
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L20c:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>(r3)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r9 = r8
        L217:
            int r10 = r2.size()
            if (r9 >= r10) goto L2d3
            java.lang.String r10 = java.lang.Integer.toString(r9)
            java.lang.Object r11 = r2.get(r9)
            k2.j r11 = (p215k2.j) r11
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            androidx.core.graphics.drawable.IconCompat r13 = r11.f61767b
            if (r13 != 0) goto L23c
            int r13 = r11.f61771f
            if (r13 == 0) goto L23c
            java.lang.String r14 = ""
            androidx.core.graphics.drawable.IconCompat r13 = androidx.core.graphics.drawable.IconCompat.c(r6, r14, r13)
            r11.f61767b = r13
        L23c:
            androidx.core.graphics.drawable.IconCompat r13 = r11.f61767b
            if (r13 == 0) goto L245
            int r13 = r13.d()
            goto L246
        L245:
            r13 = r8
        L246:
            java.lang.String r14 = "icon"
            r12.putInt(r14, r13)
            java.lang.String r13 = "title"
            java.lang.CharSequence r14 = r11.f61772g
            r12.putCharSequence(r13, r14)
            java.lang.String r13 = "actionIntent"
            android.app.PendingIntent r14 = r11.f61773h
            r12.putParcelable(r13, r14)
            android.os.Bundle r13 = r11.f61766a
            if (r13 == 0) goto L263
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>(r13)
            goto L268
        L263:
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
        L268:
            java.lang.String r13 = "android.support.allowGeneratedReplies"
            boolean r15 = r11.f61769d
            r14.putBoolean(r13, r15)
            java.lang.String r13 = "extras"
            r12.putBundle(r13, r14)
            k2.v[] r14 = r11.f61768c
            if (r14 != 0) goto L27e
            r15 = r6
        L279:
            r16 = r2
            r18 = r9
            goto L2b6
        L27e:
            int r15 = r14.length
            android.os.Bundle[] r15 = new android.os.Bundle[r15]
        L281:
            int r6 = r14.length
            if (r8 >= r6) goto L279
            r6 = r14[r8]
            r16 = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r6.getClass()
            java.lang.String r6 = "resultKey"
            r17 = r8
            r8 = 0
            r2.putString(r6, r8)
            java.lang.String r6 = "label"
            r2.putCharSequence(r6, r8)
            java.lang.String r6 = "choices"
            r2.putCharSequenceArray(r6, r8)
            java.lang.String r6 = "allowFreeFormInput"
            r18 = r9
            r9 = 0
            r2.putBoolean(r6, r9)
            r2.putBundle(r13, r8)
            r15[r17] = r2
            int r8 = r17 + 1
            r2 = r16
            r9 = r18
            goto L281
        L2b6:
            java.lang.String r2 = "remoteInputs"
            r12.putParcelableArray(r2, r15)
            java.lang.String r2 = "showsUserInterface"
            boolean r6 = r11.f61770e
            r12.putBoolean(r2, r6)
            java.lang.String r2 = "semanticAction"
            r9 = 0
            r12.putInt(r2, r9)
            r7.putBundle(r10, r12)
            int r9 = r18 + 1
            r2 = r16
            r6 = 0
            r8 = 0
            goto L217
        L2d3:
            java.lang.String r2 = "invisible_actions"
            r3.putBundle(r2, r7)
            r5.putBundle(r2, r7)
            android.os.Bundle r2 = r1.f61800q
            if (r2 != 0) goto L2e6
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r1.f61800q = r2
        L2e6:
            android.os.Bundle r2 = r1.f61800q
            r2.putBundle(r4, r3)
            android.os.Bundle r2 = r0.f61810c
            r2.putBundle(r4, r5)
        L2f0:
            android.app.Notification$Builder r2 = r0.f61808a
            android.os.Bundle r3 = r1.f61800q
            r2.setExtras(r3)
            android.app.Notification$Builder r2 = r0.f61808a
            r8 = 0
            r2.setRemoteInputHistory(r8)
            android.app.Notification$Builder r2 = r0.f61808a
            r9 = 0
            r2.setBadgeIconType(r9)
            android.app.Notification$Builder r2 = r0.f61808a
            r2.setSettingsText(r8)
            android.app.Notification$Builder r2 = r0.f61808a
            r2.setShortcutId(r8)
            android.app.Notification$Builder r2 = r0.f61808a
            r3 = 0
            r2.setTimeoutAfter(r3)
            android.app.Notification$Builder r2 = r0.f61808a
            r9 = 0
            r2.setGroupAlertBehavior(r9)
            java.lang.String r2 = r1.f61803t
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L334
            android.app.Notification$Builder r2 = r0.f61808a
            r8 = 0
            android.app.Notification$Builder r2 = r2.setSound(r8)
            android.app.Notification$Builder r2 = r2.setDefaults(r9)
            android.app.Notification$Builder r2 = r2.setLights(r9, r9, r9)
            r2.setVibrate(r8)
        L334:
            java.util.ArrayList<k2.t> r2 = r1.f61787c
            java.util.Iterator r2 = r2.iterator()
        L33a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L384
            java.lang.Object r3 = r2.next()
            k2.t r3 = (p215k2.t) r3
            android.app.Notification$Builder r4 = r0.f61808a
            r3.getClass()
            android.app.Person$Builder r5 = new android.app.Person$Builder
            r5.<init>()
            java.lang.CharSequence r6 = r3.f61830a
            android.app.Person$Builder r5 = r5.setName(r6)
            androidx.core.graphics.drawable.IconCompat r6 = r3.f61831b
            if (r6 == 0) goto L35f
            android.graphics.drawable.Icon r8 = r6.i()
            goto L360
        L35f:
            r8 = 0
        L360:
            android.app.Person$Builder r5 = r5.setIcon(r8)
            java.lang.String r6 = r3.f61832c
            android.app.Person$Builder r5 = r5.setUri(r6)
            java.lang.String r6 = r3.f61833d
            android.app.Person$Builder r5 = r5.setKey(r6)
            boolean r6 = r3.f61834e
            android.app.Person$Builder r5 = r5.setBot(r6)
            boolean r3 = r3.f61835f
            android.app.Person$Builder r3 = r5.setImportant(r3)
            android.app.Person r3 = r3.build()
            r4.addPerson(r3)
            goto L33a
        L384:
            int r2 = android.os.Build.VERSION.SDK_INT
            android.app.Notification$Builder r3 = r0.f61808a
            boolean r4 = r1.f61805v
            r3.setAllowSystemGeneratedContextualActions(r4)
            android.app.Notification$Builder r3 = r0.f61808a
            r8 = 0
            r3.setBubbleMetadata(r8)
            r3 = 31
            if (r2 < r3) goto L3a0
            int r1 = r1.f61804u
            if (r1 == 0) goto L3a0
            android.app.Notification$Builder r0 = r0.f61808a
            k2.p.a.b(r0, r1)
        L3a0:
            return
    }

    public final void a(p215k2.j r9) {
            r8 = this;
            androidx.core.graphics.drawable.IconCompat r0 = r9.f61767b
            r1 = 0
            if (r0 != 0) goto L11
            int r0 = r9.f61771f
            if (r0 == 0) goto L11
            java.lang.String r2 = ""
            androidx.core.graphics.drawable.IconCompat r0 = androidx.core.graphics.drawable.IconCompat.c(r1, r2, r0)
            r9.f61767b = r0
        L11:
            androidx.core.graphics.drawable.IconCompat r0 = r9.f61767b
            if (r0 == 0) goto L1a
            android.graphics.drawable.Icon r0 = r0.i()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            android.app.Notification$Action$Builder r2 = new android.app.Notification$Action$Builder
            java.lang.CharSequence r3 = r9.f61772g
            android.app.PendingIntent r4 = r9.f61773h
            r2.<init>(r0, r3, r4)
            r0 = 0
            k2.v[] r3 = r9.f61768c
            if (r3 == 0) goto L62
            int r4 = r3.length
            android.app.RemoteInput[] r4 = new android.app.RemoteInput[r4]
            r5 = r0
        L2d:
            int r6 = r3.length
            if (r5 >= r6) goto L56
            r6 = r3[r5]
            android.app.RemoteInput$Builder r7 = new android.app.RemoteInput$Builder
            r6.getClass()
            r7.<init>(r1)
            android.app.RemoteInput$Builder r6 = r7.setLabel(r1)
            android.app.RemoteInput$Builder r6 = r6.setChoices(r1)
            android.app.RemoteInput$Builder r6 = r6.setAllowFreeFormInput(r0)
            android.app.RemoteInput$Builder r6 = r6.addExtras(r1)
            r6.setEditChoicesBeforeSending(r0)
            android.app.RemoteInput r6 = r6.build()
            r4[r5] = r6
            int r5 = r5 + 1
            goto L2d
        L56:
            int r1 = r4.length
            r3 = r0
        L58:
            if (r3 >= r1) goto L62
            r5 = r4[r3]
            r2.addRemoteInput(r5)
            int r3 = r3 + 1
            goto L58
        L62:
            android.os.Bundle r1 = r9.f61766a
            if (r1 == 0) goto L6c
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>(r1)
            goto L71
        L6c:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L71:
            boolean r1 = r9.f61769d
            java.lang.String r4 = "android.support.allowGeneratedReplies"
            r3.putBoolean(r4, r1)
            int r4 = android.os.Build.VERSION.SDK_INT
            r2.setAllowGeneratedReplies(r1)
            java.lang.String r1 = "android.support.action.semanticAction"
            r3.putInt(r1, r0)
            r2.setSemanticAction(r0)
            r2.setContextual(r0)
            r0 = 31
            if (r4 < r0) goto L8f
            k2.p.a.a(r2)
        L8f:
            java.lang.String r0 = "android.support.action.showsUserInterface"
            boolean r9 = r9.f61770e
            r3.putBoolean(r0, r9)
            r2.addExtras(r3)
            android.app.Notification$Action r9 = r2.build()
            android.app.Notification$Builder r8 = r8.f61808a
            r8.addAction(r9)
            return
    }
}
