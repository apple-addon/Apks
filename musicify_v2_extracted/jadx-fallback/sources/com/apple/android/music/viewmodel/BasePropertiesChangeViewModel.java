package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class BasePropertiesChangeViewModel extends androidx.lifecycle.b0 implements com.apple.android.music.viewmodel.c, com.apple.android.music.viewmodel.d, com.apple.android.music.viewmodel.b {
    private static boolean DEFAULT_BOOLEAN = false;
    private static double DEFAULT_DOUBLE = 0.0d;
    private static float DEFAULT_FLOAT = 0.0f;
    private static int DEFAULT_INT = 0;
    private static long DEFAULT_LONG = 0;
    private static final java.lang.String TAG = "BasePropertiesChangeViewModel";
    private java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> eventObservers;
    private java.util.Map<java.lang.Object, java.util.List<com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver>> listOfObservers;
    private java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> liveDataAttributes;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.lifecycle.MutableLiveData {
        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
        public final void setValue(java.lang.Object r2) {
                r1 = this;
                java.lang.Object r0 = r1.getValue()
                if (r0 == r2) goto La
                super.setValue(r2)
                return
            La:
                java.lang.Object r0 = r1.getValue()
                if (r0 == 0) goto L1d
                java.lang.Object r0 = r1.getValue()
                boolean r0 = r0.equals(r2)
                if (r0 != 0) goto L1d
                super.setValue(r2)
            L1d:
                return
        }
    }

    public BasePropertiesChangeViewModel() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.eventObservers = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.liveDataAttributes = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.listOfObservers = r0
            return
    }

    private androidx.lifecycle.MutableLiveData createDistinctLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.BasePropertiesChangeViewModel$a r0 = new com.apple.android.music.viewmodel.BasePropertiesChangeViewModel$a
            r0.<init>()
            return r0
    }

    private void enforceOneToOneRelationshipOnObservable(int r3) {
            r2 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L27
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r2.eventObservers
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r2
            boolean r2 = r2.hasActiveObservers()
            if (r2 != 0) goto L1f
            goto L27
        L1f:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "A observable already exists for this event. We only allow a 1-1 relationship between events and observers"
            r2.<init>(r3)
            throw r2
        L27:
            return
    }

    private void enforceProperClassType(int r6, com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver r7) {
            r5 = this;
            java.lang.Class r0 = r7.getClass()
            java.lang.reflect.Type[] r0 = r0.getGenericInterfaces()
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 != r3) goto Lf
            r1 = r3
            goto L10
        Lf:
            r1 = r2
        L10:
            java.lang.Class r4 = r7.getClass()
            java.lang.reflect.Type r4 = r4.getGenericSuperclass()
            boolean r4 = r4 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L2f
            java.lang.Class r7 = r7.getClass()
            java.lang.reflect.Type r7 = r7.getGenericSuperclass()
            java.lang.reflect.ParameterizedType r7 = (java.lang.reflect.ParameterizedType) r7
            java.lang.reflect.Type[] r7 = r7.getActualTypeArguments()
            int r4 = r7.length
            if (r4 != r3) goto L30
            r4 = r3
            goto L31
        L2f:
            r7 = 0
        L30:
            r4 = r2
        L31:
            if (r1 != 0) goto L3e
            if (r4 == 0) goto L36
            goto L3e
        L36:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Observer MUST implement a class type!"
            r5.<init>(r6)
            throw r5
        L3e:
            if (r1 == 0) goto L7e
            r7 = r0[r2]
            java.lang.String r0 = r7.toString()
            java.lang.String r1 = "<"
            int r0 = r0.indexOf(r1)
            java.lang.String r1 = r7.toString()
            java.lang.String r2 = ">"
            int r1 = r1.indexOf(r2)
            r2 = -1
            if (r1 != r2) goto L74
            if (r0 == r2) goto L5c
            goto L74
        L5c:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Please template the observer on "
            r6.<init>(r0)
            java.lang.String r7 = r7.toString()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L74:
            java.lang.String r7 = r7.toString()
            int r0 = r0 + r3
            java.lang.String r7 = r7.substring(r0, r1)
            goto L86
        L7e:
            r7 = r7[r2]
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.String r7 = r7.getName()
        L86:
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch: java.lang.ClassNotFoundException -> L8e
            r5.enforceProperClassType(r6, r7)
            return
        L8e:
            r5 = move-exception
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
    }

    private void enforceProperClassType(int r4, java.lang.Class r5) {
            r3 = this;
            if (r5 == 0) goto L6d
            r3 = 6
            if (r4 == r3) goto L37
            r3 = 32
            if (r4 == r3) goto L34
            r3 = 23
            if (r4 == r3) goto L31
            r3 = 24
            if (r4 == r3) goto L37
            switch(r4) {
                case 28: goto L31;
                case 29: goto L2e;
                case 30: goto L31;
                default: goto L14;
            }
        L14:
            switch(r4) {
                case 39: goto L2b;
                case 40: goto L28;
                case 41: goto L37;
                default: goto L17;
            }
        L17:
            switch(r4) {
                case 45: goto L31;
                case 46: goto L28;
                case 47: goto L31;
                default: goto L1a;
            }
        L1a:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r5 = "Class enforcement for "
            java.lang.String r0 = " not defined!"
            java.lang.String r4 = J3.C1358q.d(r4, r5, r0)
            r3.<init>(r4)
            throw r3
        L28:
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            goto L39
        L2b:
            java.lang.Class<java.lang.Long> r3 = java.lang.Long.class
            goto L39
        L2e:
            java.lang.Class<kc.a> r3 = p225kc.a.class
            goto L39
        L31:
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            goto L39
        L34:
            java.lang.Class<J9.a> r3 = J9.a.class
            goto L39
        L37:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
        L39:
            if (r5 == r3) goto L6c
            boolean r0 = r5.isAssignableFrom(r3)
            if (r0 != 0) goto L6c
            boolean r0 = r3.isAssignableFrom(r5)
            if (r0 == 0) goto L48
            goto L6c
        L48:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Class mismatch for "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " , class: "
            r1.append(r4)
            r1.append(r5)
            java.lang.String r4 = " , expected class: "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L6c:
            return
        L6d:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r5 = "Please add a attributes code class type for "
            java.lang.String r4 = F9.c.a(r4, r5)
            r3.<init>(r4)
            throw r3
    }

    @Override // com.apple.android.music.viewmodel.d
    public void clearAllObservers(androidx.lifecycle.C r4) {
            r3 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r3.eventObservers
            if (r0 != 0) goto L5
            goto L25
        L5:
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r3.eventObservers
            java.lang.Object r1 = r2.get(r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r1
            r1.removeObservers(r4)
            goto Ld
        L25:
            return
    }

    @Override // com.apple.android.music.viewmodel.a
    public <T> T getAttributeValue(int r2, java.lang.Class<T> r3) {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.getAttributeValue(r2, r3, r0)
            return r1
    }

    @Override // com.apple.android.music.viewmodel.a
    public <T> T getAttributeValue(int r3, java.lang.Class<T> r4, T r5) {
            r2 = this;
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L32
            r2.enforceProperClassType(r3, r4)
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L32
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r2 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            androidx.lifecycle.MutableLiveData r2 = (androidx.lifecycle.MutableLiveData) r2
            java.lang.Object r2 = r2.getValue()
            return r2
        L32:
            if (r5 == 0) goto L35
            return r5
        L35:
            java.lang.Object r2 = r2.getDefaultValue(r4)
            return r2
    }

    public java.lang.Object getDefaultValue(java.lang.Class r1) {
            r0 = this;
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lf
            boolean r0 = com.apple.android.music.viewmodel.BasePropertiesChangeViewModel.DEFAULT_BOOLEAN
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        Lf:
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1e
            int r0 = com.apple.android.music.viewmodel.BasePropertiesChangeViewModel.DEFAULT_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1e:
            java.lang.Class<java.lang.Long> r0 = java.lang.Long.class
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2d
            long r0 = com.apple.android.music.viewmodel.BasePropertiesChangeViewModel.DEFAULT_LONG
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L2d:
            java.lang.Class<java.lang.Float> r0 = java.lang.Float.class
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3c
            float r0 = com.apple.android.music.viewmodel.BasePropertiesChangeViewModel.DEFAULT_FLOAT
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L3c:
            java.lang.Class<java.lang.Double> r0 = java.lang.Double.class
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4b
            double r0 = com.apple.android.music.viewmodel.BasePropertiesChangeViewModel.DEFAULT_DOUBLE
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
        L4b:
            r0 = 0
            return r0
    }

    public java.lang.Object getValue(int r3) {
            r2 = this;
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto Le
            r2 = 0
            return r2
        Le:
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r2 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            androidx.lifecycle.MutableLiveData r2 = (androidx.lifecycle.MutableLiveData) r2
            java.lang.Object r2 = r2.getValue()
            return r2
    }

    @Override // com.apple.android.music.viewmodel.c
    public void notifyEvent(int r2) {
            r1 = this;
            r0 = 0
            r1.notifyEvent(r2, r0)
            return
    }

    @Override // com.apple.android.music.viewmodel.c
    public void notifyEvent(int r3, java.lang.Object r4) {
            r2 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L2d
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r0
            boolean r0 = r0.hasActiveObservers()
            if (r0 == 0) goto L2d
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r2.eventObservers
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r2
            r2.postEvent(r4)
        L2d:
            return
    }

    @Override // com.apple.android.music.viewmodel.c
    public void notifyStickyEvent(int r3, java.lang.Object r4) {
            r2 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L1b
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r2.eventObservers
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r2
            r2.postEvent(r4)
        L1b:
            return
    }

    @Override // com.apple.android.music.viewmodel.d
    public void observeAttribute(int r3, com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver r4) {
            r2 = this;
            r2.enforceProperClassType(r3, r4)
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L1e
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r2 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r3, r0)
            goto L2b
        L1e:
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r2 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            r0 = r2
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
        L2b:
            androidx.lifecycle.C r2 = r4.getOwner()
            r0.observe(r2, r4)
            return
    }

    public void observeDistinctAttribute(int r3, com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver r4) {
            r2 = this;
            r2.enforceProperClassType(r3, r4)
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L1d
            androidx.lifecycle.MutableLiveData r0 = r2.createDistinctLiveData()
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r2 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r3, r0)
            goto L2a
        L1d:
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r2 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            r0 = r2
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
        L2a:
            androidx.lifecycle.C r2 = r4.getOwner()
            r0.observe(r2, r4)
            return
    }

    @Override // com.apple.android.music.viewmodel.d
    public void observeEvent(int r3, com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver r4) {
            r2 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L1b
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r2.eventObservers
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r3, r0)
            goto L28
        L1b:
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r2.eventObservers
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            r0 = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r0
        L28:
            androidx.lifecycle.C r2 = r4.getOwner()
            r0.observe(r2, r4)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r1.eventObservers
            r0.clear()
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r1.liveDataAttributes
            r0.clear()
            java.util.Map<java.lang.Object, java.util.List<com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver>> r1 = r1.listOfObservers
            r1.clear()
            return
    }

    public void postEvent(int r2) {
            r1 = this;
            r0 = 0
            r1.postEvent(r2, r0)
            return
    }

    @Override // com.apple.android.music.viewmodel.c
    public void postEvent(int r3, java.lang.Object r4) {
            r2 = this;
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L2d
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r0 = r2.eventObservers
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r0
            boolean r0 = r0.hasActiveObservers()
            if (r0 == 0) goto L2d
            java.util.Map<java.lang.Integer, com.apple.android.music.viewmodel.SingleLiveEventObservable> r2 = r2.eventObservers
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = (com.apple.android.music.viewmodel.SingleLiveEventObservable) r2
            r2.postFromBackgroundEvent(r4)
        L2d:
            return
    }

    @Override // com.apple.android.music.viewmodel.c
    public void setAndNotifyAttributeChange(int r3, java.lang.Object r4) {
            r2 = this;
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L25
            if (r4 == 0) goto L15
            java.lang.Class r0 = r4.getClass()
            r2.enforceProperClassType(r3, r0)
        L15:
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            androidx.lifecycle.MutableLiveData r3 = (androidx.lifecycle.MutableLiveData) r3
            r3.setValue(r4)
            goto L36
        L25:
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r1 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.put(r3, r0)
            r0.setValue(r4)
        L36:
            r2.toString()
            java.util.Objects.toString(r4)
            return
    }

    @Override // com.apple.android.music.viewmodel.c
    public void setAndPostAttributeChange(int r3, java.lang.Object r4) {
            r2 = this;
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L25
            if (r4 == 0) goto L15
            java.lang.Class r0 = r4.getClass()
            r2.enforceProperClassType(r3, r0)
        L15:
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r0 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            androidx.lifecycle.MutableLiveData r3 = (androidx.lifecycle.MutableLiveData) r3
            r3.postValue(r4)
            goto L36
        L25:
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            java.util.Map<java.lang.Integer, androidx.lifecycle.MutableLiveData> r1 = r2.liveDataAttributes
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.put(r3, r0)
            r0.postValue(r4)
        L36:
            r2.toString()
            java.util.Objects.toString(r4)
            return
    }

    @Override // com.apple.android.music.viewmodel.b
    public void setAttributeValue(int r1, java.lang.Object r2) {
            r0 = this;
            r0.setAndNotifyAttributeChange(r1, r2)
            return
    }
}
